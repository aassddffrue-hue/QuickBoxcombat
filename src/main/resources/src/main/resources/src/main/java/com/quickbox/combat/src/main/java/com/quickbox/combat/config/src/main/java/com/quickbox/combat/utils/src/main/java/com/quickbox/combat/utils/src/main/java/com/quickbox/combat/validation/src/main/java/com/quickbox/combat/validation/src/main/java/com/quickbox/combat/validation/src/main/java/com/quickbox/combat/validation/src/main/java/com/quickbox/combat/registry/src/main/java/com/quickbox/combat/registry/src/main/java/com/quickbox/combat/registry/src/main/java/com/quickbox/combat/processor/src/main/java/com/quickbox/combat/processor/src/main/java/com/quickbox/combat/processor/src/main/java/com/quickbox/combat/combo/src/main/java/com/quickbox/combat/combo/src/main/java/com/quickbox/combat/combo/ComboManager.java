package com.quickbox.combat.combo;

import com.quickbox.combat.QuickBoxCombat;
import com.quickbox.combat.config.ConfigManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;

import java.util.UUID;

public final class ComboManager {

    private final QuickBoxCombat plugin;
    private final ConfigManager config;
    private final ComboTracker tracker;

    public ComboManager(QuickBoxCombat plugin, ConfigManager config) {
        this.plugin = plugin;
        this.config = config;
        this.tracker = new ComboTracker();
    }

    public void onHit(Player attacker, Player target) {
        if (!config.isComboEnabled()) {
            return;
        }
        long now = System.currentTimeMillis();
        int hits = tracker.registerHit(attacker.getUniqueId(), target.getUniqueId(), now);

        if (config.isActionBarEnabled() && hits > 1) {
            attacker.sendActionBar(Component.text("Combo: ", NamedTextColor.GRAY)
                    .append(Component.text(hits, NamedTextColor.RED)));
        }
    }

    public void onPlayerDamageTaken(Player player) {
        if (!config.isResetComboOnDamageTaken()) {
            return;
        }
        tracker.remove(player.getUniqueId());
    }

    public void onPlayerDeath(Player player) {
        tracker.remove(player.getUniqueId());
        tracker.clearTarget(player.getUniqueId());
    }

    public void onPlayerQuit(UUID uuid) {
        tracker.remove(uuid);
        tracker.clearTarget(uuid);
    }

    public int trackedCombos() {
        return tracker.size();
    }

    public void clearAll() {
        tracker.clear();
    }
}
