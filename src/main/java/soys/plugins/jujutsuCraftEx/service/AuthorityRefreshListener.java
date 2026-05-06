package soys.plugins.jujutsuCraftEx.service;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerRespawnEvent;

public final class AuthorityRefreshListener implements Listener {
    private final SnapshotSyncService syncService;

    public AuthorityRefreshListener(SnapshotSyncService syncService) {
        this.syncService = syncService;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        syncService.refreshPlayerSoon(event.getPlayer());
    }

    @EventHandler
    public void onRespawn(PlayerRespawnEvent event) {
        syncService.refreshPlayerSoon(event.getPlayer());
    }

    @EventHandler
    public void onWorldChange(PlayerChangedWorldEvent event) {
        syncService.refreshPlayerSoon(event.getPlayer());
    }
}
