package com.quickbox.combat.utils;

import org.bukkit.entity.Player;

public final class PlayerUtils {

    private PlayerUtils() {
    }

    public static boolean isAlive(Player player) {
        return player != null && player.isOnline() && !player.isDead();
    }

    public static boolean isSameWorld(Player first, Player second) {
        return first != null && second != null && first.getWorld().equals(second.getWorld());
    }
}
