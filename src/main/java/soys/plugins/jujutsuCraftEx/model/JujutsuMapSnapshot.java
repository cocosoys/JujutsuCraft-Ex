package soys.plugins.jujutsuCraftEx.model;

public record JujutsuMapSnapshot(
        String subjectId,
        String authorityNodeId,
        SourceMode sourceMode,
        long version,
        long capturedAt,
        long publishedAt,
        int schemaVersion,
        double domainRadius,
        boolean vanillaMobSpawning
) {
    public static final int SCHEMA_VERSION = 1;
    private static final String SUBJECT_PREFIX = "map:global:";

    public static String subjectIdFor(String authorityNodeId) {
        return SUBJECT_PREFIX + authorityNodeId;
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

    public boolean hasSamePayload(JujutsuMapSnapshot other) {
        return other != null
                && Double.compare(domainRadius, other.domainRadius) == 0
                && vanillaMobSpawning == other.vanillaMobSpawning;
    }

    public JujutsuMapSnapshot withMetadata(long newVersion, long newCapturedAt, long newPublishedAt) {
        return new JujutsuMapSnapshot(
                subjectId,
                authorityNodeId,
                sourceMode,
                newVersion,
                newCapturedAt,
                newPublishedAt,
                schemaVersion,
                domainRadius,
                vanillaMobSpawning
        );
    }
}
