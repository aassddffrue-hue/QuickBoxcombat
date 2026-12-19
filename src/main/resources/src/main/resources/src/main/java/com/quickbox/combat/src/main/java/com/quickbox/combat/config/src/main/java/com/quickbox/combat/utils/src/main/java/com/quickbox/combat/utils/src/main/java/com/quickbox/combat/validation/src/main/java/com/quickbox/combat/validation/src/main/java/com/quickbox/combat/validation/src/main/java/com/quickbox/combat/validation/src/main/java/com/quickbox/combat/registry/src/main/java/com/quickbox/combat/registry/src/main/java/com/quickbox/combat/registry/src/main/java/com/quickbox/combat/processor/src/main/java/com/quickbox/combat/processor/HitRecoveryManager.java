package com.quickbox.combat.processor;

import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public final class HitRecoveryManager {

    private final Map<UUID, Integer> cancelledByAttacker = new ConcurrentHashMap<>();
    private final AtomicLong totalRecovery = new AtomicLong();

    public void recordCancelled(Player attacker, Player target, double damage, String reason) {
        if (attacker != null) {
            cancelledByAttacker.merge(attacker.getUniqueId(), 1, Integer::sum);
        }
        totalRecovery.incrementAndGet();
    }

    public int getCancelledCount(UUID attacker) {
        return cancelledByAttacker.getOrDefault(attacker, 0);
    }

    public long recoveryCount() {
        return totalRecovery.get();
    }

    public void clearPlayer(UUID uuid) {
        cancelledByAttacker.remove(uuid);
    }

    public void clear() {
        cancelledByAttacker.clear();
        totalRecovery.set(0);
    }
}
