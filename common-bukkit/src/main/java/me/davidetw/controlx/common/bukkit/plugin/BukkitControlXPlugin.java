package me.davidetw.controlx.common.bukkit.plugin;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.bukkit.commands.BukkitCommandManager;
import me.davidetw.controlx.common.bukkit.config.BukkitConfig;
import me.davidetw.controlx.common.bukkit.config.BukkitLanguage;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.plugin.AbstractControlXPlugin;

import java.util.LinkedHashMap;
import java.util.Map;

public abstract class BukkitControlXPlugin extends AbstractControlXPlugin {

    @Override
    public final void load() {
        super.load();
    }

    @Override
    public final void enable() {
        super.enable();
    }

    @Override
    public final void disable() {
        super.disable();

        getLocationManager().saveLocations();
    }

    @Override
    public final Map<Class<?>, String> getConfigClassFileMap() {
        return new LinkedHashMap<>() {{
            put(BukkitLanguage.class, "messages");
            put(BukkitConfig.class, "config");
        }};
    }

    @Override
    public final String getConfigPrefix() {
        return BukkitLanguage.PREFIX.getValue();
    }

    @Override
    protected final CommandManager<?> provideCommandManager() {
        return new BukkitCommandManager(this);
    }

    public abstract LocationManager getLocationManager();

}
