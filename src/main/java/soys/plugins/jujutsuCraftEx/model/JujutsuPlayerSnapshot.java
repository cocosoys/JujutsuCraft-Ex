package soys.plugins.jujutsuCraftEx.model;

import java.util.Objects;
import java.util.UUID;

public record JujutsuPlayerSnapshot(
        UUID playerId,
        String playerName,
        String authorityNodeId,
        SourceMode sourceMode,
        long version,
        long capturedAt,
        long publishedAt,
        int schemaVersion,
        double cursePower,
        double cursePowerMax,
        double curseTechnique1,
        double curseTechnique2,
        double experience,
        double fame,
        double level,
        double profession,
        String selectedTechniqueName,
        String overlayCost,
        String overlayCursePower
) {
    public static final int SCHEMA_VERSION = 1;

    public double cursePowerPercent() {
        if (cursePowerMax <= 0.0D) {
            return 0.0D;
        }
        return Math.max(0.0D, Math.min(1.0D, cursePower / cursePowerMax));
    }

    public SnapshotFreshness freshness(long now, long ttlMillis) {
        if (publishedAt <= 0L) {
            return SnapshotFreshness.UNAVAILABLE;
        }
        if (ttlMillis <= 0L) {
            return SnapshotFreshness.FRESH;
        }
        return now - publishedAt <= ttlMillis ? SnapshotFreshness.FRESH : SnapshotFreshness.STALE;
    }

    public boolean hasSamePayload(JujutsuPlayerSnapshot other) {
        return other != null
                && Double.compare(cursePower, other.cursePower) == 0
                && Double.compare(cursePowerMax, other.cursePowerMax) == 0
                && Double.compare(curseTechnique1, other.curseTechnique1) == 0
                && Double.compare(curseTechnique2, other.curseTechnique2) == 0
                && Double.compare(experience, other.experience) == 0
                && Double.compare(fame, other.fame) == 0
                && Double.compare(level, other.level) == 0
                && Double.compare(profession, other.profession) == 0
                && Objects.equals(selectedTechniqueName, other.selectedTechniqueName)
                && Objects.equals(overlayCost, other.overlayCost)
                && Objects.equals(overlayCursePower, other.overlayCursePower);
    }

    public JujutsuPlayerSnapshot withMetadata(long newVersion, long newCapturedAt, long newPublishedAt) {
        return new JujutsuPlayerSnapshot(
                playerId,
                playerName,
                authorityNodeId,
                sourceMode,
                newVersion,
                newCapturedAt,
                newPublishedAt,
                schemaVersion,
                cursePower,
                cursePowerMax,
                curseTechnique1,
                curseTechnique2,
                experience,
                fame,
                level,
                profession,
                selectedTechniqueName,
                overlayCost,
                overlayCursePower
        );
    }
}
