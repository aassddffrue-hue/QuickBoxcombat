
package com.quickbox.combat.validation;

import com.quickbox.combat.config.ConfigManager;
import org.bukkit.entity.Player;

public final class DistanceValidator {

    private final ConfigManager config;

    public DistanceValidator(ConfigManager config) {
        this.config = config;
    }

    public boolean isValid(Player attacker, Player target) {

        if (attacker == null || target == null) {
            return false;
        }

        if (!attacker.isOnline() || !target.isOnline()) {
            return false;
        }

        if (!config.isHitValidationEnabled()) {
            return true;
        }

        if (!attacker.getWorld().equals(target.getWorld())) {
            return false;
        }

        double max = config.getMaxDistance();

        if (!Double.isFinite(max) || max < 0) {
            return false;
        }

        return attacker.getLocation().distanceSquared(
                target.getLocation()
        ) <= max * max;
    }
}
