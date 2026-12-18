package com.enderdevelopment.plugin;

import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

/** Shared plugin state for the sword key. */
final class BukkitHelper {

    private static JavaPlugin plugin;
    private static NamespacedKey swordKey;

    private BukkitHelper() {
    }

    static void init(JavaPlugin pluginInstance, NamespacedKey key) {
        plugin = pluginInstance;
        swordKey = key;
    }

    static JavaPlugin plugin() {
        return plugin;
    }

    static NamespacedKey swordKey() {
        return swordKey;
    }
}
