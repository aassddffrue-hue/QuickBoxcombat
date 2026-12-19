package com.quickbox.combat.utils;

public final class CombatUtils {

    private CombatUtils() {
    }

    public static boolean isValidDamage(double damage) {
        return damage > 0.0 && !Double.isNaN(damage) && !Double.isInfinite(damage);
    }
}
