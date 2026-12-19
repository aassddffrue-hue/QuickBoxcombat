package com.quickbox.combat.validation;

import com.quickbox.combat.config.ConfigManager;
import org.bukkit.entity.Player;

public final class WorldValidator {

    private final ConfigManager config;

    public WorldValidator(ConfigManager config) {
        this.config = config;
    }

    public boolean isValid(Player attacker, Player target) {
        if (!config.isHitValidationEnabled() || !config.isRequireSameWorld()) {
            return true;
        }
        return attacker.getWorld().equals(target.getWorld());
    }
}
