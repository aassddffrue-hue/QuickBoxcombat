package com.quickbox.combat.processor;

import com.quickbox.combat.config.ConfigManager;
import com.quickbox.combat.registry.DuplicateProtection;
import com.quickbox.combat.registry.HitData;
import com.quickbox.combat.registry.HitRegistry;
import com.quickbox.combat.utils.CombatUtils;
import com.quickbox.combat.validation.HitValidator;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public final class HitProcessor {

    private final ConfigManager config;
    private final HitValidator validator;
    private final HitRegistry registry;
    private final DuplicateProtection duplicateProtection;
    private final HitRecoveryManager recoveryManager;

    public HitProcessor(ConfigManager config,
                        HitValidator validator,
                        HitRegistry registry,
                        DuplicateProtection duplicateProtection,
                        HitRecoveryManager recoveryManager) {
        this.config = config;
        this.validator = validator;
        this.registry = registry;
        this.duplicateProtection = duplicateProtection;
        this.recoveryManager = recoveryManager;
    }

    public HitResult process(EntityDamageByEntityEvent event, Player attacker, Player target) {
        if (config.isDuplicateProtectionEnabled() && duplicateProtection.isDuplicate(event)) {
            return HitResult.REJECTED_DUPLICATE;
        }

        if (event.isCancelled()) {
            recoveryManager.recordCancelled(attacker, target, event.getFinalDamage(), "cancelled");
            return HitResult.REJECTED_CANCELLED;
        }

        if (!CombatUtils.isValidDamage(event.getFinalDamage())) {
            recoveryManager.recordCancelled(attacker, target, event.getFinalDamage(), "invalid-damage");
            return HitResult.REJECTED_ENTITY;
        }

        HitResult validation = validator.validate(config, attacker, target);
        if (validation != HitResult.ACCEPTED) {
            recoveryManager.recordCancelled(attacker, target,
                    event.getFinalDamage(), validation.name());
            return validation;
        }

        HitData data = new HitData(attacker, target, event.getFinalDamage(), event.isCritical());
        registry.register(data);
        return HitResult.ACCEPTED;
    }
}
