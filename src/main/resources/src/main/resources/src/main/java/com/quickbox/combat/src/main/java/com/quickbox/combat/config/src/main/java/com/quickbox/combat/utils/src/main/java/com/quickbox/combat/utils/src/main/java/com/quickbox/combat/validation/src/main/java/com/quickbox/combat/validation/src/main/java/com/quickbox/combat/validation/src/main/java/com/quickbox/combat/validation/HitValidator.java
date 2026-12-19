package com.quickbox.combat.validation;

import com.quickbox.combat.config.ConfigManager;
import com.quickbox.combat.processor.HitResult;
import org.bukkit.entity.Player;

public final class HitValidator {

    private final DistanceValidator distanceValidator;
    private final WorldValidator worldValidator;
    private final EntityValidator entityValidator;

    public HitValidator(DistanceValidator distanceValidator,
                        WorldValidator worldValidator,
                        EntityValidator entityValidator) {
        this.distanceValidator = distanceValidator;
        this.worldValidator = worldValidator;
        this.entityValidator = entityValidator;
    }

    public HitResult validate(ConfigManager config, Player attacker, Player target) {
        if (!config.isHitValidationEnabled()) {
            return HitResult.ACCEPTED;
        }
        if (!entityValidator.isValid(attacker, target)) {
            return HitResult.REJECTED_ENTITY;
        }
        if (!worldValidator.isValid(attacker, target)) {
            return HitResult.REJECTED_WORLD;
        }
        if (!distanceValidator.isValid(attacker, target)) {
            return HitResult.REJECTED_DISTANCE;
        }
        return HitResult.ACCEPTED;
    }
}
