package soys.plugins.jujutsuCraftEx;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;
import soys.plugins.jujutsuCraftEx.bridge.HybridJujutsuAuthorityReader;
import soys.plugins.jujutsuCraftEx.cache.SnapshotCache;
import soys.plugins.jujutsuCraftEx.command.JujutsuCraftExAttributesCommand;
import soys.plugins.jujutsuCraftEx.command.JujutsuCraftExStatusCommand;
import soys.plugins.jujutsuCraftEx.config.JujutsuCraftExConfig;
import soys.plugins.jujutsuCraftEx.placeholder.JujutsuPlaceholderExpansion;
import soys.plugins.jujutsuCraftEx.service.AuthorityRefreshListener;
import soys.plugins.jujutsuCraftEx.service.GameplayExtensionService;
import soys.plugins.jujutsuCraftEx.service.SnapshotSyncService;
import soys.plugins.jujutsuCraftEx.transport.NoOpSnapshotTransport;
import soys.plugins.jujutsuCraftEx.transport.RedisSnapshotTransport;
import soys.plugins.jujutsuCraftEx.transport.SnapshotTransport;

public final class JujutsuCraftEx extends JavaPlugin {
    private JujutsuCraftExConfig appConfig;
    private SnapshotCache snapshotCache;
    private SnapshotSyncService snapshotSyncService;
    private JujutsuPlaceholderExpansion placeholderExpansion;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        reloadConfig();
        appConfig = JujutsuCraftExConfig.from(getConfig());

        snapshotCache = new SnapshotCache(getDataFolder().toPath().resolve("snapshot-cache.yml").toFile(), getLogger());
        snapshotCache.load();

        SnapshotTransport transport = createTransport(appConfig);
        snapshotSyncService = new SnapshotSyncService(
                this,
                appConfig,
                snapshotCache,
                transport,
                new HybridJujutsuAuthorityReader(getLogger()),
                new GameplayExtensionService(appConfig.gameplay())
        );
        snapshotSyncService.start();
        getServer().getPluginManager().registerEvents(new AuthorityRefreshListener(snapshotSyncService), this);

        PluginCommand statusCommand = getCommand("jjcexstatus");
        if (statusCommand != null) {
            statusCommand.setExecutor(new JujutsuCraftExStatusCommand(snapshotSyncService));
        }
        PluginCommand attributesCommand = getCommand("jjcexattr");
        if (attributesCommand != null) {
            attributesCommand.setExecutor(new JujutsuCraftExAttributesCommand(snapshotSyncService));
        }

        registerPlaceholderExpansion();
        logStartupMode();
    }

    @Override
    public void onDisable() {
        if (placeholderExpansion != null) {
            placeholderExpansion.unregister();
            placeholderExpansion = null;
        }
        if (snapshotSyncService != null) {
            snapshotSyncService.stop();
        }
    }

    private SnapshotTransport createTransport(JujutsuCraftExConfig config) {
        return switch (config.transportType()) {
            case REDIS -> new RedisSnapshotTransport(config.redis(), getLogger());
            case NONE -> new NoOpSnapshotTransport();
        };
    }

    private void registerPlaceholderExpansion() {
        if (getServer().getPluginManager().getPlugin("PlaceholderAPI") == null) {
            getLogger().info("PlaceholderAPI not found. Continuing without placeholder registration.");
            return;
        }
        placeholderExpansion = new JujutsuPlaceholderExpansion(this, snapshotSyncService);
        placeholderExpansion.register();
        getLogger().info("Registered PlaceholderAPI expansion 'jujutsucraftex'.");
    }

    private void logStartupMode() {
        getLogger().info("Node role: " + appConfig.nodeRole().name());
        getLogger().info("Authority node id: " + appConfig.authorityNodeId());
        getLogger().info("Local source mode: " + snapshotSyncService.localSourceMode().token());
        getLogger().info("Snapshot transport: " + snapshotSyncService.transportName());
    }
}
