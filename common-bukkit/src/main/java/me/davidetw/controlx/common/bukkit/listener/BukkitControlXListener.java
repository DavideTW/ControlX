package me.davidetw.controlx.common.bukkit.listener;

import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class BukkitControlXListener implements Listener {

    public BukkitControlXListener(JavaPlugin plugin) {
        this(plugin, true);
    }

    public BukkitControlXListener(JavaPlugin plugin, ConfigValue<Boolean> configValue) {
        this(plugin, configValue.getValue());
    }

    private BukkitControlXListener(JavaPlugin plugin, boolean value) {
        if (value) {
            plugin.getServer().getPluginManager().registerEvents(this, plugin);
        }
    }

}
