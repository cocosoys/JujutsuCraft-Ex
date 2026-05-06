package soys.plugins.jujutsuCraftEx.config;

import java.util.Locale;
import org.bukkit.configuration.file.FileConfiguration;

public record JujutsuCraftExConfig(
        PluginNodeRole nodeRole,
        String authorityNodeId,
        long authorityPollTicks,
        long placeholderFreshnessMs,
        long authorityHandoffStaleMs,
        long cacheFlushTicks,
        TransportType transportType,
        RedisSettings redis,
        GameplaySettings gameplay
) {
    public static JujutsuCraftExConfig from(FileConfiguration config) {
        PluginNodeRole nodeRole = PluginNodeRole.parse(config.getString("node-role"));
        String authorityNodeId = config.getString("authority-node-id", "server-1").trim();
        if (authorityNodeId.isBlank()) {
            authorityNodeId = "server-1";
        }

        return new JujutsuCraftExConfig(
                nodeRole,
                authorityNodeId,
                Math.max(20L, config.getLong("authority-poll-ticks", 40L)),
                Math.max(1000L, config.getLong("placeholder-freshness-ms", 15000L)),
                Math.max(1000L, config.getLong("authority-handoff-stale-ms", 30000L)),
                Math.max(20L, config.getLong("cache-flush-ticks", 200L)),
                TransportType.parse(config.getString("transport.type")),
                new RedisSettings(
                        config.getString("transport.redis.host", "127.0.0.1"),
                        config.getInt("transport.redis.port", 6379),
                        config.getString("transport.redis.password", ""),
                        config.getInt("transport.redis.database", 0),
                        Math.max(1000, config.getInt("transport.redis.timeout-ms", 3000)),
                        config.getString("transport.redis.player-channel", "jujutsucraftex:player"),
                        config.getString("transport.redis.map-channel", "jujutsucraftex:map")
                ),
                new GameplaySettings(
                        config.getBoolean("gameplay.enabled", true),
                        Math.max(20, config.getInt("gameplay.effect-duration-ticks", 60)),
                        Math.max(1, config.getInt("gameplay.speed-bonus-level-threshold", 10)),
                        Math.max(0, config.getInt("gameplay.speed-bonus-amplifier", 0)),
                        Math.max(1, config.getInt("gameplay.resistance-bonus-fame-threshold", 100)),
                        Math.max(0, config.getInt("gameplay.resistance-bonus-amplifier", 0)),
                        Math.max(0.0D, config.getDouble("gameplay.low-curse-power-threshold", 0.25D)),
                        Math.max(1000L, config.getLong("gameplay.low-curse-power-reminder-ms", 30000L)),
                        config.getString("gameplay.low-curse-power-message", "&cYour cursed energy is running low."),
                        config.getBoolean("gameplay.announce-technique-change", true)
                )
        );
    }

    public boolean isAuthorityNode() {
        return nodeRole.isAuthority();
    }

    public enum TransportType {
        NONE,
        REDIS;

        public static TransportType parse(String raw) {
            if (raw == null || raw.isBlank()) {
                return NONE;
            }
            try {
                return TransportType.valueOf(raw.trim().toUpperCase(Locale.ROOT));
            } catch (IllegalArgumentException ignored) {
                return NONE;
            }
        }
    }

    public record RedisSettings(
            String host,
            int port,
            String password,
            int database,
            int timeoutMs,
            String playerChannel,
            String mapChannel
    ) {}

    public record GameplaySettings(
            boolean enabled,
            int effectDurationTicks,
            int speedBonusLevelThreshold,
            int speedBonusAmplifier,
            int resistanceBonusFameThreshold,
            int resistanceBonusAmplifier,
            double lowCursePowerThreshold,
            long lowCursePowerReminderMs,
            String lowCursePowerMessage,
            boolean announceTechniqueChange
    ) {}
}
