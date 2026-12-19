package com.quickbox.combat.processor;

public enum HitResult {
    ACCEPTED,
    REJECTED_ENTITY,
    REJECTED_WORLD,
    REJECTED_DISTANCE,
    REJECTED_DUPLICATE,
    REJECTED_CANCELLED,
    RECOVERABLE
}
