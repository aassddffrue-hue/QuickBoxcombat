package com.quickbox.combat.registry;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public final class HitRegistry {

    private final Map<UUID, HitData> latestHit = new ConcurrentHashMap<>();
    private final Map<UUID, Integer> hitCount = new ConcurrentHashMap<>();
    private final AtomicLong totalHits = new AtomicLong();

    public void register(HitData data) {
        latestHit.put(data.getAttacker(), data);
        hitCount.merge(data.getAttacker(), 1, Integer::sum);
        totalHits.incrementAndGet();
    }

    public HitData getLatest(UUID attacker) {
        return latestHit.get(attacker);
    }

    public int getCount(UUID attacker) {
        return hitCount.getOrDefault(attacker, 0);
    }

    public long totalRegistered() {
        return totalHits.get();
    }

    public int trackedAttackers() {
        return hitCount.size();
    }

    public void clearPlayer(UUID uuid) {
        latestHit.remove(uuid);
        hitCount.remove(uuid);
    }

    public void clear() {
        latestHit.clear();
        hitCount.clear();
        totalHits.set(0);
    }
}
