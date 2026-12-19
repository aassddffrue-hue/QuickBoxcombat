package com.quickbox.combat.listener;

import com.quickbox.combat.combo.ComboManager;
import com.quickbox.combat.config.ConfigManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;

public final class PlayerDamageListener implements Listener {

    private final ConfigManager config;
    private final ComboManager comboManager;

    public PlayerDamageListener(ConfigManager config, ComboManager comboManager) {
        this.config = config;
        this.comboManager = comboManager;
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = false)
    public void onPlayerDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player target)) {
            return;
        }

        if (event instanceof EntityDamageByEntityEvent byEntity
                && byEntity.getDamager() instanceof Player) {
            if (target.getHealth() - event.getFinalDamage() <= 0.0) {
                comboManager.onPlayerDeath(target);
            }
            return;
        }

        if (config.isResetComboOnDamageTaken()) {
            comboManager.onPlayerDamageTaken(target);
        }

        if (target.getHealth() - event.getFinalDamage() <= 0.0) {
            comboManager.onPlayerDeath(target);
        }
    }
}
