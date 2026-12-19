package com.quickbox.combat.registry;

import org.bukkit.entity.Player;

import java.util.UUID;

public final class HitData {

    private final UUID attacker;
    private final UUID target;
    private final long timestamp;
    private final double damage;
    private final boolean critical;

    public HitData(Player attacker, Player target, double damage, boolean critical) {
        this.attacker = attacker.getUniqueId();
        this.target = target.getUniqueId();
        this.timestamp = System.currentTimeMillis();
        this.damage = damage;
        this.critical = critical;
    }

    public UUID getAttacker() {
        return attacker;
    }

    public UUID getTarget() {
        return target;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public double getDamage() {
        return damage;
    }

    public boolean isCritical() {
        return critical;
    }
}
