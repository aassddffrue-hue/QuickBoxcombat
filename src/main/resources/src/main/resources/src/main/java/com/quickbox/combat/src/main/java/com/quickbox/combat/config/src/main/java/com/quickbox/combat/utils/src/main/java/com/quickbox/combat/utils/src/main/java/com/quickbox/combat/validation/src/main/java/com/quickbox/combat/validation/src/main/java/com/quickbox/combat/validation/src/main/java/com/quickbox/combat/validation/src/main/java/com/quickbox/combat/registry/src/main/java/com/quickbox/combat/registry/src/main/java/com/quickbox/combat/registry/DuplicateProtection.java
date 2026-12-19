
package com.quickbox.combat.registry;

import org.bukkit.event.Event;

import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;

public final class DuplicateProtection {

    private final Map<Event, Boolean> processedEvents =
            Collections.synchronizedMap(new WeakHashMap<>());

    private final AtomicLong blocked = new AtomicLong();

    public boolean isDuplicate(Event event) {

        if (event == null) {
            return false;
        }

        synchronized (processedEvents) {

            if (processedEvents.containsKey(event)) {
                blocked.incrementAndGet();
                return true;
            }

            processedEvents.put(event, Boolean.TRUE);
            return false;
        }
    }

    public long blockedCount() {
        return blocked.get();
    }

    public void clear() {
        synchronized (processedEvents) {
            processedEvents.clear();
        }

        blocked.set(0);
    }
}
