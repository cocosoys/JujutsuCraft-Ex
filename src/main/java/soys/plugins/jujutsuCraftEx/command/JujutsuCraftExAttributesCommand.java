package soys.plugins.jujutsuCraftEx.command;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import soys.plugins.jujutsuCraftEx.model.JujutsuMapSnapshot;
import soys.plugins.jujutsuCraftEx.model.JujutsuPlayerSnapshot;
import soys.plugins.jujutsuCraftEx.model.SnapshotFreshness;
import soys.plugins.jujutsuCraftEx.model.SourceMode;
import soys.plugins.jujutsuCraftEx.service.SnapshotSyncService;

public final class JujutsuCraftExAttributesCommand implements CommandExecutor {
    private static final int PAGE_SIZE = 7;
    private final SnapshotSyncService syncService;

    public JujutsuCraftExAttributesCommand(SnapshotSyncService syncService) {
        this.syncService = syncService;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("jujutsucraftex.attributes")) {
            sender.sendMessage(ChatColor.RED + "你没有权限查看属性面板。");
            return true;
        }

        TargetAndPage selection = resolveTargetAndPage(sender, args);
        if (selection == null) {
            sendUsage(sender, label);
            return true;
        }

        Player target = selection.target();
        if (target == null) {
            sender.sendMessage(ChatColor.RED + "未找到目标玩家。");
            return true;
        }

        if (!canInspect(sender, target)) {
            sender.sendMessage(ChatColor.RED + "你没有权限查看其他玩家的属性面板。");
            return true;
        }

        JujutsuPlayerSnapshot playerSnapshot = syncService.resolvePlayerSnapshot(target);
        JujutsuMapSnapshot mapSnapshot = syncService.resolveMapSnapshotFor(target);
        if (playerSnapshot == null) {
            sendNoDataPanel(sender, target.getName());
            return true;
        }

        List<AttributeEntry> entries = buildEntries(target, playerSnapshot, mapSnapshot);
        int totalPages = Math.max(1, (entries.size() + PAGE_SIZE - 1) / PAGE_SIZE);
        int page = selection.page();
        if (page < 1 || page > totalPages) {
            sender.sendMessage(ChatColor.RED + "页码超出范围，可用页码: 1-" + totalPages);
            return true;
        }

        int fromIndex = (page - 1) * PAGE_SIZE;
        int toIndex = Math.min(entries.size(), fromIndex + PAGE_SIZE);
        List<AttributeEntry> currentPage = entries.subList(fromIndex, toIndex);
        sendPage(sender, label, target.getName(), page, totalPages, currentPage, target);
        return true;
    }

    private TargetAndPage resolveTargetAndPage(CommandSender sender, String[] args) {
        if (args.length == 0) {
            if (sender instanceof Player player) {
                return new TargetAndPage(player, 1);
            }
            return null;
        }

        if (args.length == 1) {
            Integer page = tryParsePage(args[0]);
            if (page != null) {
                if (sender instanceof Player player) {
                    return new TargetAndPage(player, page);
                }
                return null;
            }
            return new TargetAndPage(Bukkit.getPlayerExact(args[0]), 1);
        }

        Integer page = tryParsePage(args[1]);
        if (page == null) {
            return null;
        }
        return new TargetAndPage(Bukkit.getPlayerExact(args[0]), page);
    }

    private boolean canInspect(CommandSender sender, Player target) {
        if (!(sender instanceof Player player)) {
            return true;
        }
        if (player.getUniqueId().equals(target.getUniqueId())) {
            return true;
        }
        return sender.hasPermission("jujutsucraftex.attributes.others");
    }

    private List<AttributeEntry> buildEntries(Player target, JujutsuPlayerSnapshot playerSnapshot, JujutsuMapSnapshot mapSnapshot) {
        SnapshotFreshness freshness = syncService.freshness(playerSnapshot, mapSnapshot);
        long stalenessMillis = syncService.stalenessMillis(playerSnapshot, mapSnapshot);

        List<AttributeEntry> entries = new ArrayList<>();
        entries.add(new AttributeEntry("当前咒力", number(playerSnapshot.cursePower())));
        entries.add(new AttributeEntry("咒力上限", number(playerSnapshot.cursePowerMax())));
        entries.add(new AttributeEntry("咒力占比", String.format(Locale.US, "%.2f%%", playerSnapshot.cursePowerPercent() * 100.0D)));
        entries.add(new AttributeEntry("等级", number(playerSnapshot.level())));
        entries.add(new AttributeEntry("经验", number(playerSnapshot.experience())));
        entries.add(new AttributeEntry("名望", number(playerSnapshot.fame())));
        entries.add(new AttributeEntry("职业", number(playerSnapshot.profession())));

        entries.add(new AttributeEntry("术式槽位一", number(playerSnapshot.curseTechnique1())));
        entries.add(new AttributeEntry("术式槽位二", number(playerSnapshot.curseTechnique2())));
        entries.add(new AttributeEntry("选中术式", emptyAsUnavailable(playerSnapshot.selectedTechniqueName())));
        entries.add(new AttributeEntry("面板消耗标签", emptyAsUnavailable(playerSnapshot.overlayCost())));
        entries.add(new AttributeEntry("面板咒力标签", emptyAsUnavailable(playerSnapshot.overlayCursePower())));
        entries.add(new AttributeEntry("同步状态", freshnessLabel(freshness)));
        entries.add(new AttributeEntry("数据来源", sourceModeLabel(playerSnapshot.sourceMode())));

        entries.add(new AttributeEntry("当前节点模式", sourceModeLabel(syncService.localSourceMode())));
        entries.add(new AttributeEntry("数据版本", Long.toString(playerSnapshot.version())));
        entries.add(new AttributeEntry("数据陈旧", stalenessMillis + " ms"));
        entries.add(new AttributeEntry("权威节点", emptyAsUnavailable(playerSnapshot.authorityNodeId())));
        entries.add(new AttributeEntry("领域半径", mapSnapshot == null ? "未同步" : number(mapSnapshot.domainRadius())));
        entries.add(new AttributeEntry("原版生物刷新", mapSnapshot == null ? "未同步" : booleanLabel(mapSnapshot.vanillaMobSpawning())));
        entries.add(new AttributeEntry("玩家 UUID", target.getUniqueId().toString()));
        return entries;
    }

    private void sendPage(
            CommandSender sender,
            String label,
            String targetName,
            int page,
            int totalPages,
            List<AttributeEntry> entries,
            Player target
    ) {
        String border = ChatColor.DARK_GRAY + "+--------------------------------------------------+";
        sender.sendMessage(border);
        sender.sendMessage(ChatColor.DARK_GRAY + "| "
                + ChatColor.GOLD + "JujutsuCraft 属性面板 "
                + ChatColor.GRAY + targetName
                + ChatColor.DARK_GRAY + " [" + page + "/" + totalPages + "]");
        sender.sendMessage(ChatColor.DARK_GRAY + "| "
                + ChatColor.YELLOW + (page == 1 ? "重要数据" : "扩展属性")
                + ChatColor.GRAY + "  每页展示 7 项");
        sender.sendMessage(border);
        for (AttributeEntry entry : entries) {
            sender.sendMessage(ChatColor.DARK_GRAY + "| "
                    + ChatColor.YELLOW + entry.label()
                    + ChatColor.GRAY + ": "
                    + ChatColor.AQUA + entry.value());
        }
        sender.sendMessage(border);

        String nextHint;
        if (totalPages <= 1) {
            nextHint = "/" + label;
        } else if (sender instanceof Player player && player.getUniqueId().equals(target.getUniqueId())) {
            nextHint = "/" + label + " " + Math.min(totalPages, page + 1);
        } else {
            nextHint = "/" + label + " " + targetName + " " + Math.min(totalPages, page + 1);
        }

        String pageHint = page < totalPages ? "下一页: " + nextHint : "已是最后一页";
        sender.sendMessage(ChatColor.DARK_GRAY + "| "
                + ChatColor.GRAY + pageHint);
        sender.sendMessage(border);
    }

    private void sendNoDataPanel(CommandSender sender, String targetName) {
        String border = ChatColor.DARK_GRAY + "+--------------------------------------------------+";
        sender.sendMessage(border);
        sender.sendMessage(ChatColor.DARK_GRAY + "| "
                + ChatColor.GOLD + "JujutsuCraft 属性面板 "
                + ChatColor.GRAY + targetName);
        sender.sendMessage(border);
        sender.sendMessage(ChatColor.DARK_GRAY + "| "
                + ChatColor.RED + "当前没有可用的玩家快照数据。");
        sender.sendMessage(ChatColor.DARK_GRAY + "| "
                + ChatColor.GRAY + "请确认 Hybrid 读数或跨服同步链路是否正常。");
        sender.sendMessage(border);
    }

    private void sendUsage(CommandSender sender, String label) {
        sender.sendMessage(ChatColor.RED + "用法: /" + label + " [玩家名] [页码]");
        sender.sendMessage(ChatColor.GRAY + "示例: /" + label + " 2");
        sender.sendMessage(ChatColor.GRAY + "示例: /" + label + " soys 3");
    }

    private static Integer tryParsePage(String raw) {
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    private static String number(double value) {
        if (Math.floor(value) == value) {
            return Long.toString((long) value);
        }
        return String.format(Locale.US, "%.2f", value);
    }

    private static String booleanLabel(boolean value) {
        return value ? "开启" : "关闭";
    }

    private static String emptyAsUnavailable(String value) {
        return value == null || value.isBlank() ? "未同步" : value;
    }

    private static String sourceModeLabel(SourceMode sourceMode) {
        return switch (sourceMode) {
            case HYBRID_LIVE -> "Hybrid 实时";
            case HYBRID_DEGRADED -> "Hybrid 降级";
            case PAPER_READONLY -> "Paper 只读";
            case GROUP_READONLY -> "群组服只读";
            case UNAVAILABLE -> "不可用";
        };
    }

    private static String freshnessLabel(SnapshotFreshness freshness) {
        return switch (freshness) {
            case FRESH -> "新鲜";
            case STALE -> "陈旧";
            case UNAVAILABLE -> "不可用";
        };
    }

    private record AttributeEntry(String label, String value) {}

    private record TargetAndPage(Player target, int page) {}
}
