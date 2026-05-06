package soys.plugins.jujutsuCraftEx.transport;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;
import org.bukkit.configuration.InvalidConfigurationException;
import soys.plugins.jujutsuCraftEx.config.JujutsuCraftExConfig.RedisSettings;
import soys.plugins.jujutsuCraftEx.model.JujutsuMapSnapshot;
import soys.plugins.jujutsuCraftEx.model.JujutsuPlayerSnapshot;

public final class RedisSnapshotTransport implements SnapshotTransport {
    private final RedisSettings settings;
    private final Logger logger;
    private volatile boolean running;
    private volatile Thread subscriberThread;
    private volatile SnapshotTransportListener listener;

    public RedisSnapshotTransport(RedisSettings settings, Logger logger) {
        this.settings = settings;
        this.logger = logger;
    }

    @Override
    public void start(SnapshotTransportListener listener) {
        this.listener = listener;
        if (running) {
            return;
        }
        running = true;
        subscriberThread = new Thread(this::runSubscriberLoop, "jujutsucraftex-redis-subscriber");
        subscriberThread.setDaemon(true);
        subscriberThread.start();
    }

    @Override
    public void stop() {
        running = false;
        Thread thread = subscriberThread;
        if (thread != null) {
            thread.interrupt();
        }
    }

    @Override
    public void publishPlayer(JujutsuPlayerSnapshot snapshot) throws Exception {
        publish(settings.playerChannel(), SnapshotCodec.encodePlayer(snapshot));
    }

    @Override
    public void publishMap(JujutsuMapSnapshot snapshot) throws Exception {
        publish(settings.mapChannel(), SnapshotCodec.encodeMap(snapshot));
    }

    @Override
    public String name() {
        return "redis";
    }

    private void runSubscriberLoop() {
        while (running) {
            try (Socket socket = openSocket();
                 BufferedInputStream input = new BufferedInputStream(socket.getInputStream());
                 BufferedOutputStream output = new BufferedOutputStream(socket.getOutputStream())) {
                authenticateAndSelect(output, input);
                socket.setSoTimeout(0);
                writeCommand(output, "SUBSCRIBE", settings.playerChannel(), settings.mapChannel());
                output.flush();

                RespReader reader = new RespReader(input);
                while (running) {
                    Object response = reader.read();
                    if (!(response instanceof List<?> items) || items.isEmpty()) {
                        continue;
                    }
                    String messageType = String.valueOf(items.get(0));
                    if (!"message".equalsIgnoreCase(messageType) || items.size() < 3) {
                        continue;
                    }

                    String channel = Objects.toString(items.get(1), "");
                    String payload = Objects.toString(items.get(2), "");
                    if (channel.equals(settings.playerChannel())) {
                        handlePlayerPayload(payload);
                    } else if (channel.equals(settings.mapChannel())) {
                        handleMapPayload(payload);
                    }
                }
            } catch (Exception exception) {
                if (running) {
                    logger.warning("Redis subscriber disconnected: " + exception.getMessage());
                    sleepQuietly(2000L);
                }
            }
        }
    }

    private void publish(String channel, String payload) throws IOException {
        try (Socket socket = openSocket();
             BufferedInputStream input = new BufferedInputStream(socket.getInputStream());
             BufferedOutputStream output = new BufferedOutputStream(socket.getOutputStream())) {
            authenticateAndSelect(output, input);
            writeCommand(output, "PUBLISH", channel, payload);
            output.flush();
            new RespReader(input).read();
        }
    }

    private Socket openSocket() throws IOException {
        Socket socket = new Socket();
        socket.connect(new InetSocketAddress(settings.host(), settings.port()), settings.timeoutMs());
        socket.setSoTimeout(settings.timeoutMs());
        return socket;
    }

    private void authenticateAndSelect(OutputStream output, InputStream input) throws IOException {
        RespReader reader = new RespReader(input);
        if (settings.password() != null && !settings.password().isBlank()) {
            writeCommand(output, "AUTH", settings.password());
            output.flush();
            reader.read();
        }
        if (settings.database() > 0) {
            writeCommand(output, "SELECT", Integer.toString(settings.database()));
            output.flush();
            reader.read();
        }
    }

    private void handlePlayerPayload(String payload) {
        try {
            listener.onPlayerSnapshot(SnapshotCodec.decodePlayer(payload));
        } catch (InvalidConfigurationException exception) {
            logger.warning("Failed to decode player snapshot from Redis: " + exception.getMessage());
        }
    }

    private void handleMapPayload(String payload) {
        try {
            listener.onMapSnapshot(SnapshotCodec.decodeMap(payload));
        } catch (InvalidConfigurationException exception) {
            logger.warning("Failed to decode map snapshot from Redis: " + exception.getMessage());
        }
    }

    private static void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }

    private static void writeCommand(OutputStream output, String... parts) throws IOException {
        output.write(("*" + parts.length + "\r\n").getBytes(StandardCharsets.UTF_8));
        for (String part : parts) {
            byte[] bytes = part.getBytes(StandardCharsets.UTF_8);
            output.write(("$" + bytes.length + "\r\n").getBytes(StandardCharsets.UTF_8));
            output.write(bytes);
            output.write("\r\n".getBytes(StandardCharsets.UTF_8));
        }
    }

    private static final class RespReader {
        private final InputStream input;

        private RespReader(InputStream input) {
            this.input = input;
        }

        private Object read() throws IOException {
            int prefix = input.read();
            if (prefix == -1) {
                throw new IOException("Redis connection closed.");
            }
            return switch ((char) prefix) {
                case '+' -> readLine();
                case '-' -> throw new IOException(readLine());
                case ':' -> Long.parseLong(readLine());
                case '$' -> readBulkString();
                case '*' -> readArray();
                default -> throw new IOException("Unsupported RESP frame: " + (char) prefix);
            };
        }

        private String readLine() throws IOException {
            StringBuilder builder = new StringBuilder();
            int current;
            while ((current = input.read()) != -1) {
                if (current == '\r') {
                    int next = input.read();
                    if (next != '\n') {
                        throw new IOException("Invalid RESP line ending.");
                    }
                    return builder.toString();
                }
                builder.append((char) current);
            }
            throw new IOException("Unexpected end of stream.");
        }

        private Object readBulkString() throws IOException {
            int length = Integer.parseInt(readLine());
            if (length < 0) {
                return null;
            }
            byte[] bytes = input.readNBytes(length);
            if (bytes.length != length) {
                throw new IOException("Unexpected end of bulk string.");
            }
            int cr = input.read();
            int lf = input.read();
            if (cr != '\r' || lf != '\n') {
                throw new IOException("Invalid bulk string terminator.");
            }
            return new String(bytes, StandardCharsets.UTF_8);
        }

        private List<Object> readArray() throws IOException {
            int length = Integer.parseInt(readLine());
            List<Object> values = new ArrayList<>(Math.max(0, length));
            for (int index = 0; index < length; index++) {
                values.add(read());
            }
            return values;
        }
    }
}
