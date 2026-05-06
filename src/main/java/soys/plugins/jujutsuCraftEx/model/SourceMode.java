package soys.plugins.jujutsuCraftEx.model;

public enum SourceMode {
    HYBRID_LIVE("hybrid-live"),
    HYBRID_DEGRADED("hybrid-degraded"),
    PAPER_READONLY("paper-readonly"),
    GROUP_READONLY("group-readonly"),
    UNAVAILABLE("unavailable");

    private final String token;

    SourceMode(String token) {
        this.token = token;
    }

    public String token() {
        return token;
    }
}
