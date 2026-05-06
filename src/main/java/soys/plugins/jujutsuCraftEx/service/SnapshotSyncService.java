package soys.plugins.jujutsuCraftEx.service;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Logger;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;
import soys.plugins.jujutsuCraftEx.bridge.HybridJujutsuAuthorityReader;
import soys.plugins.jujutsuCraftEx.cache.SnapshotCache;
import soys.plugins.jujutsuCraftEx.config.JujutsuCraftExConfig;
import soys.plugins.jujutsuCraftEx.model.JujutsuMapSnapshot;
import soys.plugins.jujutsuCraftEx.model.JujutsuPlayerSnapshot;
import soys.plugins.jujutsuCraftEx.model.SnapshotFreshness;
import soys.plugins.jujutsuCraftEx.model.SourceMode;
import soys.plugins.jujutsuCraftEx.transport.SnapshotTransport;
import soys.plugins.jujutsuCraftEx.transport.SnapshotTransportListener;

public final class SnapshotSyncService implements SnapshotTransportListener {
    private final JavaPlugin plugin;
    private final Logger logger;
    private final JujutsuCraftExConfig config;
    private final SnapshotCache cache;
    private final SnapshotTransport transport;
    private final HybridJujutsuAuthorityReader authorityReader;
    private final GameplayExtensionService gameplayExtensionService;
    private BukkitTask pollTask;
    private BukkitTask flushTask;
    private volatile boolean authorityDegradedLogged;

    public SnapshotSyncService(
            JavaPlugin plugin,
            JujutsuCraftExConfig config,
            SnapshotCache cache,
            SnapshotTransport transport,
            HybridJujutsuAuthorityReader authorityReader,
            GameplayExtensionService gameplayExtensionService
    ) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
        this.config = config;
        this.cache = cache;
        this.transport = transport;
        this.authorityReader = authorityReader;
        this.gameplayExtensionService = gameplayExtensionService;
    }

    public void start() {
        try {
            transport.start(this);
        } catch (Exception exception) {
            logger.warning("Snapshot transport failed to start: " + exception.getMessage());
        }

        if (config.isAuthorityNode()) {
            pollTask = plugin.getServer().getScheduler().runTaskTimer(plugin, this::pollAuthorityState, 1L, config.authorityPollTicks());
        }
        flushTask = plugin.getServer().getScheduler().runTaskTimerAsynchronously(plugin, cache::saveIfDirty, config.cacheFlushTicks(), config.cacheFlushTicks());
    }

    public void stop() {
        if (pollTask != null) {
            pollTask.cancel();
        }
        if (flushTask != null) {
            flushTask.cancel();
        }
        transport.stop();
        cache.saveNow();
    }

    public SourceMode localSourceMode() {
        if (!config.isAuthorityNode()) {
            return config.nodeRole().sourceMode();
        }
        return authorityReader.isAvailable() ? SourceMode.HYBRID_LIVE : SourceMode.HYBRID_DEGRADED;
    }

    public String transportName() {
        return transport.name();
    }

    public JujutsuPlayerSnapshot resolvePlayerSnapshot(Player player) {
        JujutsuPlayerSnapshot snapshot = cache.getPlayerSnapshot(player.getUniqueId());
        if (snapshot != null) {
            return snapshot;
        }
        if (!config.isAuthorityNode() || !authorityReader.isAvailable()) {
            return null;
        }
        return authorityReader.readPlayer(player, config.authorityNodeId())
                .map(raw -> {
                    JujutsuPlayerSnapshot hydrated = raw.withMetadata(1L, raw.capturedAt(), System.currentTimeMillis());
                    cache.putPlayerSnapshot(hydrated);
                    return hydrated;
                })
                .orElse(null);
    }

    public JujutsuMapSnapshot resolveMapSnapshotFor(Player player) {
        JujutsuPlayerSnapshot playerSnapshot = resolvePlayerSnapshot(player);
        if (playerSnapshot != null) {
            JujutsuMapSnapshot cachedMap = cache.getMapSnapshot(JujutsuMapSnapshot.subjectIdFor(playerSnapshot.authorityNodeId()));
            if (cachedMap != null) {
                return cachedMap;
            }
        }
        if (!config.isAuthorityNode() || !authorityReader.isAvailable()) {
            return null;
        }
        World world = player.getWorld();
        return authorityReader.readGlobalMapSnapshot(world, config.authorityNodeId())
                .map(raw -> {
                    JujutsuMapSnapshot existing = cache.getMapSnapshot(raw.subjectId());
                    long version = nextMapVersion(existing, raw);
                    JujutsuMapSnapshot hydrated = raw.withMetadata(version, raw.capturedAt(), System.currentTimeMillis());
                    cache.putMapSnapshot(hydrated);
                    return hydrated;
                })
                .orElse(null);
    }

    public void refreshPlayerSoon(Player player) {
        if (!config.isAuthorityNode()) {
            return;
        }
        plugin.getServer().getScheduler().runTaskLater(plugin, () -> refreshPlayer(player), 1L);
    }

    public SnapshotFreshness freshness(JujutsuPlayerSnapshot snapshot) {
        if (snapshot == null) {
            return SnapshotFreshness.UNAVAILABLE;
        }
        return snapshot.freshness(System.currentTimeMillis(), config.placeholderFreshnessMs());
    }

    public SnapshotFreshness freshness(JujutsuPlayerSnapshot playerSnapshot, JujutsuMapSnapshot mapSnapshot) {
        SnapshotFreshness playerFreshness = freshness(playerSnapshot);
        SnapshotFreshness mapFreshness = mapSnapshot == null
                ? SnapshotFreshness.UNAVAILABLE
                : mapSnapshot.freshness(System.currentTimeMillis(), config.placeholderFreshnessMs());
        if (playerFreshness == SnapshotFreshness.UNAVAILABLE || mapFreshness == SnapshotFreshness.UNAVAILABLE) {
            return SnapshotFreshness.UNAVAILABLE;
        }
        if (playerFreshness == SnapshotFreshness.STALE || mapFreshness == SnapshotFreshness.STALE) {
            return SnapshotFreshness.STALE;
        }
        return SnapshotFreshness.FRESH;
    }

    public long stalenessMillis(JujutsuPlayerSnapshot playerSnapshot, JujutsuMapSnapshot mapSnapshot) {
        long now = System.currentTimeMillis();
        long playerAge = playerSnapshot == null || playerSnapshot.publishedAt() <= 0L
                ? 0L
                : Math.max(0L, now - playerSnapshot.publishedAt());
        long mapAge = mapSnapshot == null || mapSnapshot.publishedAt() <= 0L
                ? 0L
                : Math.max(0L, now - mapSnapshot.publishedAt());
        return Math.max(playerAge, mapAge);
    }

    @Override
    public void onPlayerSnapshot(JujutsuPlayerSnapshot incoming) {
        JujutsuPlayerSnapshot existing = cache.getPlayerSnapshot(incoming.playerId());
        if (shouldAcceptPlayerSnapshot(existing, incoming)) {
            cache.putPlayerSnapshot(incoming);
        }
    }

    @Override
    public void onMapSnapshot(JujutsuMapSnapshot incoming) {
        JujutsuMapSnapshot existing = cache.getMapSnapshot(incoming.subjectId());
        if (shouldAcceptMapSnapshot(existing, incoming)) {
            cache.putMapSnapshot(incoming);
        }
    }

    private void pollAuthorityState() {
        if (!config.isAuthorityNode()) {
            return;
        }
        if (!authorityReader.isAvailable()) {
            if (!authorityDegradedLogged) {
                logger.warning("Hybrid authority mode is enabled, but JujutsuCraft could not be reflected. Running in degraded mode.");
                authorityDegradedLogged = true;
            }
            return;
        }
        authorityDegradedLogged = false;
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            refreshPlayer(player);
        }
        if (!plugin.getServer().getWorlds().isEmpty()) {
            refreshMap(plugin.getServer().getWorlds().get(0));
        }
    }

    private void refreshPlayer(Player player) {
        if (!player.isOnline()) {
            return;
        }
        Optional<JujutsuPlayerSnapshot> maybeSnapshot = authorityReader.readPlayer(player, config.authorityNodeId());
        if (maybeSnapshot.isEmpty()) {
            return;
        }

        JujutsuPlayerSnapshot raw = maybeSnapshot.get();
        JujutsuPlayerSnapshot existing = cache.getPlayerSnapshot(player.getUniqueId());
        long version = nextPlayerVersion(existing, raw);
        JujutsuPlayerSnapshot hydrated = raw.withMetadata(version, raw.capturedAt(), System.currentTimeMillis());
        cache.putPlayerSnapshot(hydrated);
        gameplayExtensionService.apply(player, hydrated, existing);
        try {
            transport.publishPlayer(hydrated);
        } catch (Exception exception) {
            logger.warning("Failed to publish player snapshot: " + exception.getMessage());
        }
    }

    private void refreshMap(World world) {
        Optional<JujutsuMapSnapshot> maybeSnapshot = authorityReader.readGlobalMapSnapshot(world, config.authorityNodeId());
        if (maybeSnapshot.isEmpty()) {
            return;
        }

        JujutsuMapSnapshot raw = maybeSnapshot.get();
        JujutsuMapSnapshot existing = cache.getMapSnapshot(raw.subjectId());
        long version = nextMapVersion(existing, raw);
        JujutsuMapSnapshot hydrated = raw.withMetadata(version, raw.capturedAt(), System.currentTimeMillis());
        cache.putMapSnapshot(hydrated);
        try {
            transport.publishMap(hydrated);
        } catch (Exception exception) {
            logger.warning("Failed to publish map snapshot: " + exception.getMessage());
        }
    }

    private long nextPlayerVersion(JujutsuPlayerSnapshot existing, JujutsuPlayerSnapshot incoming) {
        if (existing == null || !Objects.equals(existing.authorityNodeId(), incoming.authorityNodeId())) {
            return 1L;
        }
        return existing.hasSamePayload(incoming) ? existing.version() : existing.version() + 1L;
    }

    private long nextMapVersion(JujutsuMapSnapshot existing, JujutsuMapSnapshot incoming) {
        if (existing == null || !Objects.equals(existing.authorityNodeId(), incoming.authorityNodeId())) {
            return 1L;
        }
        return existing.hasSamePayload(incoming) ? existing.version() : existing.version() + 1L;
    }

    private boolean shouldAcceptPlayerSnapshot(JujutsuPlayerSnapshot existing, JujutsuPlayerSnapshot incoming) {
        if (existing == null) {
            return true;
        }
        if (Objects.equals(existing.authorityNodeId(), incoming.authorityNodeId())) {
            if (incoming.version() > existing.version()) {
                return true;
            }
            if (incoming.version() == existing.version()) {
                if (!existing.hasSamePayload(incoming)) {
                    logger.warning("Rejected conflicting player snapshot with same version for " + incoming.playerId());
                    return false;
                }
                return true;
            }
            return false;
        }

        SnapshotFreshness freshness = existing.freshness(System.currentTimeMillis(), config.authorityHandoffStaleMs());
        if (freshness != SnapshotFreshness.STALE) {
            logger.fine("Rejected competing authority for subject " + incoming.playerId());
            return false;
        }
        return incoming.version() >= 1L;
    }

    private boolean shouldAcceptMapSnapshot(JujutsuMapSnapshot existing, JujutsuMapSnapshot incoming) {
        if (existing == null) {
            return true;
        }
        if (!Objects.equals(existing.subjectId(), incoming.subjectId())) {
            return false;
        }
        if (!Objects.equals(existing.authorityNodeId(), incoming.authorityNodeId())) {
            SnapshotFreshness freshness = existing.freshness(System.currentTimeMillis(), config.authorityHandoffStaleMs());
            return freshness == SnapshotFreshness.STALE && incoming.version() >= 1L;
        }
        if (incoming.version() > existing.version()) {
            return true;
        }
        if (incoming.version() == existing.version()) {
            if (!existing.hasSamePayload(incoming)) {
                logger.warning("Rejected conflicting map snapshot with same version from " + incoming.authorityNodeId());
                return false;
            }
            return true;
        }
        return false;
    }
}
