package com.quickbox.combat.combo;

import java.util.UUID;

public final class ComboData {

    private final UUID target;
    private int hits;
    private long lastHitTime;

    public ComboData(UUID target) {
        this.target = target;
        this.hits = 0;
        this.lastHitTime = 0L;
    }

    public UUID getTarget() {
        return target;
    }

    public int getHits() {
        return hits;
    }

    public long getLastHitTime() {
        return lastHitTime;
    }

    public void increment(long now) {
        this.hits++;
        this.lastHitTime = now;
    }

    public void reset() {
        this.hits = 0;
        this.lastHitTime = 0L;
    }
}
