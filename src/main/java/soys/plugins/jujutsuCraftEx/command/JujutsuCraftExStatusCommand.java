package soys.plugins.jujutsuCraftEx.command;

import java.util.Locale;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import soys.plugins.jujutsuCraftEx.model.JujutsuMapSnapshot;
import soys.plugins.jujutsuCraftEx.model.JujutsuPlayerSnapshot;
import soys.plugins.jujutsuCraftEx.service.SnapshotSyncService;

public final class JujutsuCraftExStatusCommand implements CommandExecutor {
    private final SnapshotSyncService syncService;

    public JujutsuCraftExStatusCommand(SnapshotSyncService syncService) {
        this.syncService = syncService;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("jujutsucraftex.status")) {
            sender.sendMessage(ChatColor.RED + "You do not have permission to run this command.");
            return true;
        }

        Player target;
        if (args.length >= 1) {
            target = Bukkit.getPlayerExact(args[0]);
            if (target == null) {
                sender.sendMessage(ChatColor.RED + "Player not found.");
                return true;
            }
        } else if (sender instanceof Player player) {
            target = player;
        } else {
            sender.sendMessage(ChatColor.RED + "Console must specify a player.");
            return true;
        }

        JujutsuPlayerSnapshot playerSnapshot = syncService.resolvePlayerSnapshot(target);
        JujutsuMapSnapshot mapSnapshot = syncService.resolveMapSnapshotFor(target);
        sender.sendMessage(ChatColor.GOLD + "[JujutsuCraft-Ex] target=" + target.getName());
        sender.sendMessage(ChatColor.YELLOW + "source_mode=" + syncService.localSourceMode().token()
                + " transport=" + syncService.transportName());
        if (playerSnapshot == null) {
            sender.sendMessage(ChatColor.RED + "No player snapshot available.");
            return true;
        }

        sender.sendMessage(ChatColor.GRAY + "sync_status=" + syncService.freshness(playerSnapshot, mapSnapshot).token()
                + " version=" + playerSnapshot.version()
                + " authority=" + playerSnapshot.authorityNodeId());
        sender.sendMessage(ChatColor.GRAY + "curse_power=" + format(playerSnapshot.cursePower())
                + "/" + format(playerSnapshot.cursePowerMax())
                + " (" + String.format(Locale.US, "%.2f", playerSnapshot.cursePowerPercent() * 100.0D) + "%)");
        sender.sendMessage(ChatColor.GRAY + "level=" + format(playerSnapshot.level())
                + " fame=" + format(playerSnapshot.fame())
                + " exp=" + format(playerSnapshot.experience()));
        sender.sendMessage(ChatColor.GRAY + "profession=" + format(playerSnapshot.profession())
                + " technique_1=" + format(playerSnapshot.curseTechnique1())
                + " technique_2=" + format(playerSnapshot.curseTechnique2()));
        sender.sendMessage(ChatColor.GRAY + "selected_technique_name=" + playerSnapshot.selectedTechniqueName());
        if (mapSnapshot != null) {
            sender.sendMessage(ChatColor.GRAY + "domain_radius=" + format(mapSnapshot.domainRadius())
                    + " vanilla_mob_spawning=" + mapSnapshot.vanillaMobSpawning());
        }
        return true;
    }

    private static String format(double value) {
        if (Math.floor(value) == value) {
            return Long.toString((long) value);
        }
        return String.format(Locale.US, "%.2f", value);
    }
}
