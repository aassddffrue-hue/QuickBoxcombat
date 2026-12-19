package com.quickbox.combat.listener;

import com.quickbox.combat.combo.ComboManager;
import com.quickbox.combat.config.ConfigManager;
import com.quickbox.combat.processor.HitProcessor;
import com.quickbox.combat.processor.HitRecoveryManager;
import com.quickbox.combat.processor.HitResult;
import com.quickbox.combat.registry.DuplicateProtection;
import com.quickbox.combat.registry.HitRegistry;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public final class CombatListener implements Listener {

    private final ConfigManager config;
    private final HitProcessor processor;
    private final HitRegistry registry;
    private final DuplicateProtection duplicateProtection;
    private final HitRecoveryManager recoveryManager;
    private final ComboManager comboManager;

    public CombatListener(ConfigManager config,
                          HitProcessor processor,
                          HitRegistry registry,
                          DuplicateProtection duplicateProtection,
                          HitRecoveryManager recoveryManager,
                          ComboManager comboManager) {
        this.config = config;
        this.processor = processor;
        this.registry = registry;
        this.duplicateProtection = duplicateProtection;
        this.recoveryManager = recoveryManager;
        this.comboManager = comboManager;
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = false)
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player attacker)) {
            return;
        }
        if (!(event.getEntity() instanceof Player target)) {
            return;
        }

        HitResult result = processor.process(event, attacker, target);

        if (result == HitResult.ACCEPTED) {
            comboManager.onHit(attacker, target);
        }

        if (config.isDebugEnabled()) {
            String line = "[QuickBoxCombat] "
                    + attacker.getName() + " -> " + target.getName()
                    + " | result=" + result
                    + " | dmg=" + event.getFinalDamage()
                    + " | registered=" + registry.totalRegistered()
                    + " | blockedDuplicates=" + duplicateProtection.blockedCount()
                    + " | cancelledEvents=" + recoveryManager.recoveryCount();

            if (config.isDebugLogToConsole()) {
                Bukkit.getLogger().info(line);
            }
            if (config.isDebugLogToAdmin()) {
                for (Player online : Bukkit.getOnlinePlayers()) {
                    if (online.hasPermission("quickbox.combat.admin")) {
                        online.sendMessage(line);
                    }
                }
            }
        }
    }
}
