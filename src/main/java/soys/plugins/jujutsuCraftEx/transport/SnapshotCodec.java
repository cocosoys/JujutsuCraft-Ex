package soys.plugins.jujutsuCraftEx.transport;

import java.util.UUID;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import soys.plugins.jujutsuCraftEx.model.JujutsuMapSnapshot;
import soys.plugins.jujutsuCraftEx.model.JujutsuPlayerSnapshot;
import soys.plugins.jujutsuCraftEx.model.SourceMode;

public final class SnapshotCodec {
    private SnapshotCodec() {}

    public static String encodePlayer(JujutsuPlayerSnapshot snapshot) {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("kind", "player");
        yaml.set("player-id", snapshot.playerId().toString());
        yaml.set("player-name", snapshot.playerName());
        yaml.set("authority-node-id", snapshot.authorityNodeId());
        yaml.set("source-mode", snapshot.sourceMode().name());
        yaml.set("version", snapshot.version());
        yaml.set("captured-at", snapshot.capturedAt());
        yaml.set("published-at", snapshot.publishedAt());
        yaml.set("schema-version", snapshot.schemaVersion());
        yaml.set("curse-power", snapshot.cursePower());
        yaml.set("curse-power-max", snapshot.cursePowerMax());
        yaml.set("curse-technique-1", snapshot.curseTechnique1());
        yaml.set("curse-technique-2", snapshot.curseTechnique2());
        yaml.set("experience", snapshot.experience());
        yaml.set("fame", snapshot.fame());
        yaml.set("level", snapshot.level());
        yaml.set("profession", snapshot.profession());
        yaml.set("selected-technique-name", snapshot.selectedTechniqueName());
        yaml.set("overlay-cost", snapshot.overlayCost());
        yaml.set("overlay-curse-power", snapshot.overlayCursePower());
        return yaml.saveToString();
    }

    public static JujutsuPlayerSnapshot decodePlayer(String payload) throws InvalidConfigurationException {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.loadFromString(payload);
        return new JujutsuPlayerSnapshot(
                UUID.fromString(yaml.getString("player-id")),
                yaml.getString("player-name", ""),
                yaml.getString("authority-node-id", ""),
                SourceMode.valueOf(yaml.getString("source-mode", SourceMode.UNAVAILABLE.name())),
                yaml.getLong("version"),
                yaml.getLong("captured-at"),
                yaml.getLong("published-at"),
                yaml.getInt("schema-version", JujutsuPlayerSnapshot.SCHEMA_VERSION),
                yaml.getDouble("curse-power"),
                yaml.getDouble("curse-power-max"),
                yaml.getDouble("curse-technique-1"),
                yaml.getDouble("curse-technique-2"),
                yaml.getDouble("experience"),
                yaml.getDouble("fame"),
                yaml.getDouble("level"),
                yaml.getDouble("profession"),
                yaml.getString("selected-technique-name", ""),
                yaml.getString("overlay-cost", ""),
                yaml.getString("overlay-curse-power", "")
        );
    }

    public static String encodeMap(JujutsuMapSnapshot snapshot) {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("kind", "map");
        yaml.set("subject-id", snapshot.subjectId());
        yaml.set("authority-node-id", snapshot.authorityNodeId());
        yaml.set("source-mode", snapshot.sourceMode().name());
        yaml.set("version", snapshot.version());
        yaml.set("captured-at", snapshot.capturedAt());
        yaml.set("published-at", snapshot.publishedAt());
        yaml.set("schema-version", snapshot.schemaVersion());
        yaml.set("domain-radius", snapshot.domainRadius());
        yaml.set("vanilla-mob-spawning", snapshot.vanillaMobSpawning());
        return yaml.saveToString();
    }

    public static JujutsuMapSnapshot decodeMap(String payload) throws InvalidConfigurationException {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.loadFromString(payload);
        return new JujutsuMapSnapshot(
                yaml.getString("subject-id", "global"),
                yaml.getString("authority-node-id", ""),
                SourceMode.valueOf(yaml.getString("source-mode", SourceMode.UNAVAILABLE.name())),
                yaml.getLong("version"),
                yaml.getLong("captured-at"),
                yaml.getLong("published-at"),
                yaml.getInt("schema-version", JujutsuMapSnapshot.SCHEMA_VERSION),
                yaml.getDouble("domain-radius"),
                yaml.getBoolean("vanilla-mob-spawning")
        );
    }
}
