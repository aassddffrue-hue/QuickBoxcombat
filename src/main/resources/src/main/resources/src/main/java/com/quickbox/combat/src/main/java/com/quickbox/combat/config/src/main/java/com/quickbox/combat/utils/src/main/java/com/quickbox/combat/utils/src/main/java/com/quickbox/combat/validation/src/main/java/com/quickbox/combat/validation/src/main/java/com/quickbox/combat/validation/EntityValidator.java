package com.quickbox.combat.validation;

import com.quickbox.combat.config.ConfigManager;
import org.bukkit.entity.Player;

public final class EntityValidator {

    private final ConfigManager config;

    public EntityValidator(ConfigManager config) {
        this.config = config;
    }

    public boolean isValid(Player attacker, Player target) {
        if (attacker == null || target == null) {
            return false;
        }
        if (attacker.equals(target)) {
            return false;
        }
        if (!attacker.isOnline() || !target.isOnline()) {
            return false;
        }
        if (config.isRequireAlive()) {
            return !attacker.isDead() && !target.isDead();
        }
        return true;
    }
}
