package com.quickbox.combat.validation;

import com.quickbox.combat.config.ConfigManager;
import org.bukkit.entity.Player;

public final class DistanceValidator {

    private final ConfigManager config;

    public DistanceValidator(ConfigManager config) {
        this.config = config;
    }

    public boolean isValid(Player attacker, Player target) {
        if (!config.isHitValidationEnabled()) {
            return true;
        }
        if (attacker.getWorld() != target.getWorld()) {
            return true;
        }
        double max = config.getMaxDistance();
        return attacker.getLocation().distanceSquared(target.getLocation()) <= (max * max);
    }
}
