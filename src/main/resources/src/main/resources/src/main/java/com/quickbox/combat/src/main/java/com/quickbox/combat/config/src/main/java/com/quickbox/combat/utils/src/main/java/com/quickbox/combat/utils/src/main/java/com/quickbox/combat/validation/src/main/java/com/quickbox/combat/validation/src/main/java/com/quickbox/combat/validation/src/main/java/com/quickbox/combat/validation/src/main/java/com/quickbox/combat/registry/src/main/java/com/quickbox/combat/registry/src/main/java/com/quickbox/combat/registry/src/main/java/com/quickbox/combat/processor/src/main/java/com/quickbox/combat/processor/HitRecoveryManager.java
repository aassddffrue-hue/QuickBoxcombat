
package com.quickbox.combat.processor;

import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public final class HitRecoveryManager {

    private final Map<UUID, Integer> cancelledByAttacker =
            new ConcurrentHashMap<>();

    private final AtomicLong totalCancelled = new AtomicLong();

    public void recordCancelled(
            Player attacker,
            Player target,
            double damage,
            String reason
    ) {
        if (attacker == null || target == null) {
            return;
        }

        if (!Double.isFinite(damage) || damage <= 0) {
            return;
        }

        cancelledByAttacker.merge(
                attacker.getUniqueId(),
                1,
                Integer::sum
        );

        totalCancelled.incrementAndGet();
    }

    public int getCancelledCount(UUID attacker) {
        if (attacker == null) {
            return 0;
        }

        return cancelledByAttacker.getOrDefault(attacker, 0);
    }

    public long recoveryCount() {
        return totalCancelled.get();
    }

    public void clearPlayer(UUID uuid) {
        if (uuid != null) {
            cancelledByAttacker.remove(uuid);
        }
    }

    public void clear() {
        cancelledByAttacker.clear();
        totalCancelled.set(0);
    }
}
