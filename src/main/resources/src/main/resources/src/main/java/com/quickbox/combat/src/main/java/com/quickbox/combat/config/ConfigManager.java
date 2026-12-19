package com.quickbox.combat.config;

import com.quickbox.combat.QuickBoxCombat;
import org.bukkit.configuration.file.FileConfiguration;

public final class ConfigManager {

    private final QuickBoxCombat plugin;

    private boolean hitValidationEnabled;
    private double maxDistance;
    private boolean requireSameWorld;
    private boolean requireAlive;

    private boolean comboEnabled;
    private boolean actionBarEnabled;
    private boolean resetComboOnDamageTaken;

    private boolean duplicateProtectionEnabled;

    private boolean debugEnabled;
    private boolean debugLogToConsole;
    private boolean debugLogToAdmin;

    public ConfigManager(QuickBoxCombat plugin) {
        this.plugin = plugin;
    }

    public void load() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();
        FileConfiguration c = plugin.getConfig();

        hitValidationEnabled = c.getBoolean("hit-validation.enabled", true);
        maxDistance = c.getDouble("hit-validation.max-distance", 4.5);
        requireSameWorld = c.getBoolean("hit-validation.require-same-world", true);
        requireAlive = c.getBoolean("hit-validation.require-alive", true);

        comboEnabled = c.getBoolean("combo.enabled", true);
        actionBarEnabled = c.getBoolean("combo.actionbar", true);
        resetComboOnDamageTaken = c.getBoolean("combo.reset-on-damage-taken", false);

        duplicateProtectionEnabled = c.getBoolean("duplicate-protection.enabled", true);

        debugEnabled = c.getBoolean("debug.enabled", false);
        debugLogToConsole = c.getBoolean("debug.log-to-console", true);
        debugLogToAdmin = c.getBoolean("debug.log-to-admin", false);
    }

    public boolean isHitValidationEnabled() {
        return hitValidationEnabled;
    }

    public double getMaxDistance() {
        return maxDistance;
    }

    public boolean isRequireSameWorld() {
        return requireSameWorld;
    }

    public boolean isRequireAlive() {
        return requireAlive;
    }

    public boolean isComboEnabled() {
        return comboEnabled;
    }

    public boolean isActionBarEnabled() {
        return actionBarEnabled;
    }

    public boolean isResetComboOnDamageTaken() {
        return resetComboOnDamageTaken;
    }

    public boolean isDuplicateProtectionEnabled() {
        return duplicateProtectionEnabled;
    }

    public boolean isDebugEnabled() {
        return debugEnabled;
    }

    public boolean isDebugLogToConsole() {
        return debugLogToConsole;
    }

    public boolean isDebugLogToAdmin() {
        return debugLogToAdmin;
    }
}
