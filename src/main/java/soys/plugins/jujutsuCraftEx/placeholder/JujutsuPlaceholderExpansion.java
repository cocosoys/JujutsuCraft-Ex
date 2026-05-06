package soys.plugins.jujutsuCraftEx.placeholder;

import java.util.Locale;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import soys.plugins.jujutsuCraftEx.model.JujutsuMapSnapshot;
import soys.plugins.jujutsuCraftEx.model.JujutsuPlayerSnapshot;
import soys.plugins.jujutsuCraftEx.model.SnapshotFreshness;
import soys.plugins.jujutsuCraftEx.service.SnapshotSyncService;

public final class JujutsuPlaceholderExpansion extends PlaceholderExpansion {
    private final JavaPlugin plugin;
    private final SnapshotSyncService syncService;

    public JujutsuPlaceholderExpansion(JavaPlugin plugin, SnapshotSyncService syncService) {
        this.plugin = plugin;
        this.syncService = syncService;
    }

    @Override
    public @NotNull String getIdentifier() {
        return "jujutsucraftex";
    }

    @Override
    public @NotNull String getAuthor() {
        return "Codex";
    }

    @Override
    public @NotNull String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onPlaceholderRequest(Player player, @NotNull String params) {
        String key = params.toLowerCase(Locale.ROOT);
        if ("source_mode".equals(key)) {
            return syncService.localSourceMode().token();
        }
        if (player == null) {
            return fallback(key);
        }

        JujutsuPlayerSnapshot snapshot = syncService.resolvePlayerSnapshot(player);
        JujutsuMapSnapshot mapSnapshot = syncService.resolveMapSnapshotFor(player);
        SnapshotFreshness freshness = syncService.freshness(snapshot, mapSnapshot);

        return switch (key) {
            case "sync_status" -> freshness.token();
            case "staleness_ms" -> Long.toString(syncService.stalenessMillis(snapshot, mapSnapshot));
            case "curse_power" -> number(snapshot == null ? 0.0D : snapshot.cursePower());
            case "curse_power_max" -> number(snapshot == null ? 0.0D : snapshot.cursePowerMax());
            case "curse_power_percent" -> snapshot == null
                    ? "0"
                    : String.format(Locale.US, "%.2f", snapshot.cursePowerPercent() * 100.0D);
            case "level" -> number(snapshot == null ? 0.0D : snapshot.level());
            case "profession" -> number(snapshot == null ? 0.0D : snapshot.profession());
            case "experience" -> number(snapshot == null ? 0.0D : snapshot.experience());
            case "fame" -> number(snapshot == null ? 0.0D : snapshot.fame());
            case "technique_1" -> number(snapshot == null ? 0.0D : snapshot.curseTechnique1());
            case "technique_2" -> number(snapshot == null ? 0.0D : snapshot.curseTechnique2());
            case "selected_technique_name" -> snapshot == null ? "" : snapshot.selectedTechniqueName();
            case "overlay_cost" -> snapshot == null ? "" : snapshot.overlayCost();
            case "overlay_curse_power" -> snapshot == null ? "" : snapshot.overlayCursePower();
            case "domain_radius" -> number(mapSnapshot == null ? 0.0D : mapSnapshot.domainRadius());
            case "vanilla_mob_spawning" -> Boolean.toString(mapSnapshot != null && mapSnapshot.vanillaMobSpawning());
            default -> null;
        };
    }

    private static String fallback(String key) {
        return switch (key) {
            case "sync_status", "source_mode" -> "unavailable";
            case "staleness_ms",
                    "curse_power",
                    "curse_power_max",
                    "curse_power_percent",
                    "level",
                    "profession",
                    "experience",
                    "fame",
                    "technique_1",
                    "technique_2",
                    "domain_radius" -> "0";
            case "vanilla_mob_spawning" -> "false";
            default -> "";
        };
    }

    private static String number(double value) {
        if (Math.floor(value) == value) {
            return Long.toString((long) value);
        }
        return String.format(Locale.US, "%.2f", value);
    }
}
