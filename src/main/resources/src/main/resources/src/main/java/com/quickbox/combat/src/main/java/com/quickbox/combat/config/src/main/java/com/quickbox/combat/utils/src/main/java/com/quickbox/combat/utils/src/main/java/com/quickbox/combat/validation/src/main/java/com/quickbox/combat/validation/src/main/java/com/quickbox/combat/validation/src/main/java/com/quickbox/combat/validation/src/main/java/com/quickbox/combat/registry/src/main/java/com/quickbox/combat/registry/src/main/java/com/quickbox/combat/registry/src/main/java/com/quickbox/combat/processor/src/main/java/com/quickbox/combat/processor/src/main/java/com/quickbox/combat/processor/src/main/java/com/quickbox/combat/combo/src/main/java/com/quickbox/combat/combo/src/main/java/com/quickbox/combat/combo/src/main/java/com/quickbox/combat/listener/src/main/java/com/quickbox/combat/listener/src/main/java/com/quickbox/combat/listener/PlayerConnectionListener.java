package com.quickbox.combat.listener;

import com.quickbox.combat.combo.ComboManager;
import com.quickbox.combat.processor.HitRecoveryManager;
import com.quickbox.combat.registry.DuplicateProtection;
import com.quickbox.combat.registry.HitRegistry;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public final class PlayerConnectionListener implements Listener {

    private final HitRegistry hitRegistry;
    private final DuplicateProtection duplicateProtection;
    private final HitRecoveryManager recoveryManager;
    private final ComboManager comboManager;

    public PlayerConnectionListener(HitRegistry hitRegistry,
                                    DuplicateProtection duplicateProtection,
                                    HitRecoveryManager recoveryManager,
                                    ComboManager comboManager) {
        this.hitRegistry = hitRegistry;
        this.duplicateProtection = duplicateProtection;
        this.recoveryManager = recoveryManager;
        this.comboManager = comboManager;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        var uuid = event.getPlayer().getUniqueId();
        hitRegistry.clearPlayer(uuid);
        recoveryManager.clearPlayer(uuid);
        comboManager.onPlayerQuit(uuid);
    }
}
