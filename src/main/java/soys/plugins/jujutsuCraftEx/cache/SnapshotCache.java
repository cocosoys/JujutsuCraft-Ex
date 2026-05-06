package soys.plugins.jujutsuCraftEx.cache;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import soys.plugins.jujutsuCraftEx.model.JujutsuMapSnapshot;
import soys.plugins.jujutsuCraftEx.model.JujutsuPlayerSnapshot;
import soys.plugins.jujutsuCraftEx.model.SourceMode;

public final class SnapshotCache {
    private final File file;
    private final Logger logger;
    private final Map<UUID, JujutsuPlayerSnapshot> playerSnapshots = new ConcurrentHashMap<>();
    private final Map<String, JujutsuMapSnapshot> mapSnapshots = new ConcurrentHashMap<>();
    private volatile boolean dirty;

    public SnapshotCache(File file, Logger logger) {
        this.file = file;
        this.logger = logger;
    }

    public synchronized void load() {
        playerSnapshots.clear();
        mapSnapshots.clear();
        if (!file.exists()) {
            return;
        }

        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        ConfigurationSection playersSection = yaml.getConfigurationSection("players");
        if (playersSection != null) {
            for (String key : playersSection.getKeys(false)) {
                ConfigurationSection section = playersSection.getConfigurationSection(key);
                if (section == null) {
                    continue;
                }
                UUID playerId = UUID.fromString(section.getString("player-id", key));
                playerSnapshots.put(playerId, new JujutsuPlayerSnapshot(
                        playerId,
                        section.getString("player-name", ""),
                        section.getString("authority-node-id", ""),
                        SourceMode.valueOf(section.getString("source-mode", SourceMode.UNAVAILABLE.name())),
                        section.getLong("version"),
                        section.getLong("captured-at"),
                        section.getLong("published-at"),
                        section.getInt("schema-version", JujutsuPlayerSnapshot.SCHEMA_VERSION),
                        section.getDouble("curse-power"),
                        section.getDouble("curse-power-max"),
                        section.getDouble("curse-technique-1"),
                        section.getDouble("curse-technique-2"),
                        section.getDouble("experience"),
                        section.getDouble("fame"),
                        section.getDouble("level"),
                        section.getDouble("profession"),
                        section.getString("selected-technique-name", ""),
                        section.getString("overlay-cost", ""),
                        section.getString("overlay-curse-power", "")
                ));
            }
        }

        ConfigurationSection mapsSection = yaml.getConfigurationSection("maps");
        if (mapsSection != null) {
            for (String key : mapsSection.getKeys(false)) {
                ConfigurationSection section = mapsSection.getConfigurationSection(key);
                if (section == null) {
                    continue;
                }
                String subjectId = section.getString("subject-id", decodeKey(key));
                String authorityNodeId = section.getString("authority-node-id", "");
                mapSnapshots.put(subjectId, new JujutsuMapSnapshot(
                        subjectId,
                        authorityNodeId,
                        SourceMode.valueOf(section.getString("source-mode", SourceMode.UNAVAILABLE.name())),
                        section.getLong("version"),
                        section.getLong("captured-at"),
                        section.getLong("published-at"),
                        section.getInt("schema-version", JujutsuMapSnapshot.SCHEMA_VERSION),
                        section.getDouble("domain-radius"),
                        section.getBoolean("vanilla-mob-spawning")
                ));
            }
        }
        dirty = false;
    }

    public synchronized void saveIfDirty() {
        if (dirty) {
            saveNow();
        }
    }

    public synchronized void saveNow() {
        try {
            if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
                logger.warning("Could not create plugin data directory for snapshot cache.");
                return;
            }
            YamlConfiguration yaml = new YamlConfiguration();
            for (JujutsuPlayerSnapshot snapshot : playerSnapshots.values()) {
                String root = "players." + snapshot.playerId();
                yaml.set(root + ".player-id", snapshot.playerId().toString());
                yaml.set(root + ".player-name", snapshot.playerName());
                yaml.set(root + ".authority-node-id", snapshot.authorityNodeId());
                yaml.set(root + ".source-mode", snapshot.sourceMode().name());
                yaml.set(root + ".version", snapshot.version());
                yaml.set(root + ".captured-at", snapshot.capturedAt());
                yaml.set(root + ".published-at", snapshot.publishedAt());
                yaml.set(root + ".schema-version", snapshot.schemaVersion());
                yaml.set(root + ".curse-power", snapshot.cursePower());
                yaml.set(root + ".curse-power-max", snapshot.cursePowerMax());
                yaml.set(root + ".curse-technique-1", snapshot.curseTechnique1());
                yaml.set(root + ".curse-technique-2", snapshot.curseTechnique2());
                yaml.set(root + ".experience", snapshot.experience());
                yaml.set(root + ".fame", snapshot.fame());
                yaml.set(root + ".level", snapshot.level());
                yaml.set(root + ".profession", snapshot.profession());
                yaml.set(root + ".selected-technique-name", snapshot.selectedTechniqueName());
                yaml.set(root + ".overlay-cost", snapshot.overlayCost());
                yaml.set(root + ".overlay-curse-power", snapshot.overlayCursePower());
            }
            for (JujutsuMapSnapshot snapshot : mapSnapshots.values()) {
                String root = "maps." + encodeKey(snapshot.subjectId());
                yaml.set(root + ".subject-id", snapshot.subjectId());
                yaml.set(root + ".authority-node-id", snapshot.authorityNodeId());
                yaml.set(root + ".source-mode", snapshot.sourceMode().name());
                yaml.set(root + ".version", snapshot.version());
                yaml.set(root + ".captured-at", snapshot.capturedAt());
                yaml.set(root + ".published-at", snapshot.publishedAt());
                yaml.set(root + ".schema-version", snapshot.schemaVersion());
                yaml.set(root + ".domain-radius", snapshot.domainRadius());
                yaml.set(root + ".vanilla-mob-spawning", snapshot.vanillaMobSpawning());
            }
            yaml.save(file);
            dirty = false;
        } catch (IOException exception) {
            logger.warning("Failed to save snapshot cache: " + exception.getMessage());
        }
    }

    public JujutsuPlayerSnapshot getPlayerSnapshot(UUID playerId) {
        return playerSnapshots.get(playerId);
    }

    public JujutsuMapSnapshot getMapSnapshot(String subjectId) {
        return mapSnapshots.get(subjectId);
    }

    public void putPlayerSnapshot(JujutsuPlayerSnapshot snapshot) {
        playerSnapshots.put(snapshot.playerId(), snapshot);
        dirty = true;
    }

    public void putMapSnapshot(JujutsuMapSnapshot snapshot) {
        mapSnapshots.put(snapshot.subjectId(), snapshot);
        dirty = true;
    }

    private static String encodeKey(String raw) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(raw.getBytes(StandardCharsets.UTF_8));
    }

    private static String decodeKey(String encoded) {
        return new String(Base64.getUrlDecoder().decode(encoded), StandardCharsets.UTF_8);
    }
}
