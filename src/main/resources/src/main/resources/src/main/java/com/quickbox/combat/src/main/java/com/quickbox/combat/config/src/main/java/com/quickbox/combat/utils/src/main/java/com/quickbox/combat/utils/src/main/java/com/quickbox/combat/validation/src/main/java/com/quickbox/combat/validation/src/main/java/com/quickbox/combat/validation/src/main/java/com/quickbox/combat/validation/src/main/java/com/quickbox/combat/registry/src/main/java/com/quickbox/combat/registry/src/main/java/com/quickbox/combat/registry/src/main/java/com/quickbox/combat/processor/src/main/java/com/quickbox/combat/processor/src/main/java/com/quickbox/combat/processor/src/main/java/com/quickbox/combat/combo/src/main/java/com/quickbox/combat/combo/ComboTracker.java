package com.quickbox.combat.combo;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class ComboTracker {

    private final Map<UUID, ComboData> combos = new ConcurrentHashMap<>();

    public int registerHit(UUID attacker, UUID target, long now) {
        ComboData data = combos.get(attacker);
        if (data == null || !data.getTarget().equals(target)) {
            data = new ComboData(target);
            combos.put(attacker, data);
        }
        data.increment(now);
        return data.getHits();
    }

    public ComboData get(UUID attacker) {
        return combos.get(attacker);
    }

    public void remove(UUID attacker) {
        combos.remove(attacker);
    }

    public void clearTarget(UUID target) {
        combos.entrySet().removeIf(entry -> entry.getValue().getTarget().equals(target));
    }

    public int size() {
        return combos.size();
    }

    public void clear() {
        combos.clear();
    }
}
