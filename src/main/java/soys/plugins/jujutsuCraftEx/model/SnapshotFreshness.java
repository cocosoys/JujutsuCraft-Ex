package soys.plugins.jujutsuCraftEx.model;

public enum SnapshotFreshness {
    FRESH("fresh"),
    STALE("stale"),
    UNAVAILABLE("unavailable");

    private final String token;

    SnapshotFreshness(String token) {
        this.token = token;
    }

    public String token() {
        return token;
    }
}
