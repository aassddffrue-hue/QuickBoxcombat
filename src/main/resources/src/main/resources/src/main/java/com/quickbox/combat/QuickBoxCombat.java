
package com.quickbox.combat;

import com.quickbox.combat.combo.ComboManager;
import com.quickbox.combat.config.ConfigManager;
import com.quickbox.combat.listener.CombatListener;
import com.quickbox.combat.listener.PlayerConnectionListener;
import com.quickbox.combat.listener.PlayerDamageListener;
import com.quickbox.combat.processor.HitProcessor;
import com.quickbox.combat.processor.HitRecoveryManager;
import com.quickbox.combat.registry.DuplicateProtection;
import com.quickbox.combat.registry.HitRegistry;
import com.quickbox.combat.validation.DistanceValidator;
import com.quickbox.combat.validation.EntityValidator;
import com.quickbox.combat.validation.HitValidator;
import com.quickbox.combat.validation.WorldValidator;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public final class QuickBoxCombat extends JavaPlugin {

    private ConfigManager configManager;
    private HitRegistry hitRegistry;
    private DuplicateProtection duplicateProtection;
    private HitRecoveryManager hitRecoveryManager;
    private ComboManager comboManager;

    @Override
    public void onEnable() {

        saveDefaultConfig();

        configManager = new ConfigManager(this);
        configManager.load();

        hitRegistry = new HitRegistry();
        duplicateProtection = new DuplicateProtection();
        hitRecoveryManager = new HitRecoveryManager();

        HitValidator validator = new HitValidator(
                new DistanceValidator(configManager),
                new WorldValidator(configManager),
                new EntityValidator(configManager)
        );

        HitProcessor hitProcessor = new HitProcessor(
                configManager,
                validator,
                hitRegistry,
                duplicateProtection,
                hitRecoveryManager
        );

        comboManager = new ComboManager(this, configManager);

        getServer().getPluginManager().registerEvents(
                new CombatListener(
                        configManager,
                        hitProcessor,
                        hitRegistry,
                        duplicateProtection,
                        hitRecoveryManager,
                        comboManager
                ), this
        );

        getServer().getPluginManager().registerEvents(
                new PlayerDamageListener(configManager, comboManager), this
        );

        getServer().getPluginManager().registerEvents(
                new PlayerConnectionListener(
                        hitRegistry,
                        duplicateProtection,
                        hitRecoveryManager,
                        comboManager
                ), this
        );

        getLogger().info("QuickBoxCombat enabled successfully!");
    }

    @Override
    public void onDisable() {

        if (comboManager != null) {
            comboManager.clearAll();
        }

        if (hitRegistry != null) {
            hitRegistry.clear();
        }

        if (duplicateProtection != null) {
            duplicateProtection.clear();
        }

        if (hitRecoveryManager != null) {
            hitRecoveryManager.clear();
        }

        getLogger().info("QuickBoxCombat disabled.");
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {

        if (!sender.hasPermission("quickbox.combat.admin")) {
            sender.sendMessage("You do not have permission.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage("Usage: /qbcombat <stats|reload>");
            return true;
        }

        switch (args[0].toLowerCase()) {

            case "stats" -> {
                sender.sendMessage("Registered hits: "
                        + hitRegistry.totalRegistered());

                sender.sendMessage("Duplicate events blocked: "
                        + duplicateProtection.blockedCount());

                sender.sendMessage("Cancelled events recorded: "
                        + hitRecoveryManager.recoveryCount());
            }

            case "reload" -> {
                reloadConfig();
                configManager.load();
                sender.sendMessage("QuickBoxCombat config reloaded!");
            }

            default -> sender.sendMessage(
                    "Unknown subcommand. Use stats or reload."
            );
        }

        return true;
    }
}
