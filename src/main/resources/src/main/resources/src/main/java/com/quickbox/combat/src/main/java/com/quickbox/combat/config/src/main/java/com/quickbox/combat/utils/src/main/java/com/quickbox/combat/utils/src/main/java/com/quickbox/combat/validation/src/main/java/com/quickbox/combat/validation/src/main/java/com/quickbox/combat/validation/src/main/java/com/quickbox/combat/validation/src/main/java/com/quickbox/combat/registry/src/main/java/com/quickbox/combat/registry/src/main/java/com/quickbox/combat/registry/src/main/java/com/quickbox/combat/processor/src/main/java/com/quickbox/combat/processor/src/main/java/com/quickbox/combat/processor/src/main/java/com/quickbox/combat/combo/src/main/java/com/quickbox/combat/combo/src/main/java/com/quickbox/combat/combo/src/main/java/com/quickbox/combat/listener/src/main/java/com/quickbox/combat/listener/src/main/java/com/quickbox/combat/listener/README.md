# QuickBoxCombat

Advanced Hit Registration plugin for QuickBox PvP (Paper / Purpur 1.21.1, Java 21).

## Build

mvn clean package

Output: target/QuickBoxCombat.jar

## Install

1. Put QuickBoxCombat.jar into plugins/
2. Start the server
3. Edit plugins/QuickBoxCombat/config.yml
4. Use /qbcombat reload

## Commands

- /qbcombat stats — show registered hits, blocked duplicate events, cancelled events
- /qbcombat reload — reload config

## Permissions

- quickbox.combat.admin (default: op)

## Features

- PvP hit validation (entity, world, distance, alive state)
- Consecutive hit / combo tracking without time-based merging or dropping
- Duplicate protection per actual Event instance (WeakHashMap), so two real fast hits are both counted
- Safe recording of cancelled/recoverable events without applying double damage
- No NMS, no Reflection, no unsafe threading
- Per-player cleanup on quit

## Limits

- A packet that never reached the server cannot be recovered by Bukkit/Paper API; this plugin only processes real server events.
- Does not modify vanilla invulnerability or apply extra damage.
