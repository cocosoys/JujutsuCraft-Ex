package soys.plugins.jujutsuCraftEx.config;

import java.util.Locale;
import soys.plugins.jujutsuCraftEx.model.SourceMode;

public enum PluginNodeRole {
    HYBRID_AUTHORITY(true, SourceMode.HYBRID_LIVE),
    PAPER_READONLY(false, SourceMode.PAPER_READONLY),
    GROUP_READONLY(false, SourceMode.GROUP_READONLY);

    private final boolean authority;
    private final SourceMode sourceMode;

    PluginNodeRole(boolean authority, SourceMode sourceMode) {
        this.authority = authority;
        this.sourceMode = sourceMode;
    }

    public boolean isAuthority() {
        return authority;
    }

    public SourceMode sourceMode() {
        return sourceMode;
    }

    public static PluginNodeRole parse(String raw) {
        if (raw == null || raw.isBlank()) {
            return HYBRID_AUTHORITY;
        }
        try {
            return PluginNodeRole.valueOf(raw.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ignored) {
            return HYBRID_AUTHORITY;
        }
    }
}
