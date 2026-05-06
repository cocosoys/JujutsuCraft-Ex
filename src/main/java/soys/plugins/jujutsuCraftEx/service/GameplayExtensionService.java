package soys.plugins.jujutsuCraftEx.service;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import soys.plugins.jujutsuCraftEx.config.JujutsuCraftExConfig.GameplaySettings;
import soys.plugins.jujutsuCraftEx.model.JujutsuPlayerSnapshot;

public final class GameplayExtensionService {
    private final GameplaySettings settings;
    private final Map<UUID, Long> lowPowerReminders = new ConcurrentHashMap<>();

    public GameplayExtensionService(GameplaySettings settings) {
        this.settings = settings;
    }

    public void apply(Player player, JujutsuPlayerSnapshot current, JujutsuPlayerSnapshot previous) {
        if (!settings.enabled()) {
            return;
        }

        applyConfiguredEffects(player, current);
        notifyTechniqueChange(player, current, previous);
        notifyLowCursePower(player, current);
    }

    private void applyConfiguredEffects(Player player, JujutsuPlayerSnapshot snapshot) {
        PotionEffectType speed = PotionEffectType.getByName("SPEED");
        if (speed != null && snapshot.level() >= settings.speedBonusLevelThreshold()) {
            player.addPotionEffect(new PotionEffect(speed, settings.effectDurationTicks(), settings.speedBonusAmplifier(), true, false, true));
        }

        PotionEffectType resistance = PotionEffectType.getByName("DAMAGE_RESISTANCE");
        if (resistance == null) {
            resistance = PotionEffectType.getByName("RESISTANCE");
        }
        if (resistance != null && snapshot.fame() >= settings.resistanceBonusFameThreshold()) {
            player.addPotionEffect(new PotionEffect(resistance, settings.effectDurationTicks(), settings.resistanceBonusAmplifier(), true, false, true));
        }
    }

    private void notifyTechniqueChange(Player player, JujutsuPlayerSnapshot current, JujutsuPlayerSnapshot previous) {
        if (!settings.announceTechniqueChange()) {
            return;
        }
        if (current.selectedTechniqueName() == null || current.selectedTechniqueName().isBlank()) {
            return;
        }
        if (previous == null || !Objects.equals(previous.selectedTechniqueName(), current.selectedTechniqueName())) {
            player.sendMessage(ChatColor.AQUA + "Technique synchronized: " + current.selectedTechniqueName());
        }
    }

    private void notifyLowCursePower(Player player, JujutsuPlayerSnapshot snapshot) {
        if (snapshot.cursePowerPercent() > settings.lowCursePowerThreshold()) {
            return;
        }

        long now = System.currentTimeMillis();
        long previousReminder = lowPowerReminders.getOrDefault(player.getUniqueId(), 0L);
        if (now - previousReminder < settings.lowCursePowerReminderMs()) {
            return;
        }

        lowPowerReminders.put(player.getUniqueId(), now);
        player.sendMessage(ChatColor.translateAlternateColorCodes('&', settings.lowCursePowerMessage()));
    }
}
