package me.davidetw.controlx.common.bukkit.plugin;

import me.davidetw.controlx.common.bukkit.commands.BukkitCommandManager;
import me.davidetw.controlx.common.bukkit.config.BukkitConfig;
import me.davidetw.controlx.common.bukkit.config.BukkitLanguage;
import me.davidetw.controlx.common.bukkit.control.BukkitControlManager;
import me.davidetw.controlx.common.bukkit.gui.GuiManager;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.commands.manager.CommandManager;
import me.davidetw.controlx.common.control.ControlManager;
import me.davidetw.controlx.common.plugin.AbstractControlXPlugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.LinkedHashMap;
import java.util.Map;

public abstract class BukkitControlXPlugin extends AbstractControlXPlugin {

    private final JavaPlugin javaPlugin;
    private BukkitControlManager controlManager;

    public BukkitControlXPlugin(JavaPlugin javaPlugin) {
        this.javaPlugin = javaPlugin;
    }

    @Override
    public final void load() {
        super.load();
    }

    @Override
    public final void enable() {
        controlManager = new BukkitControlManager();

        super.enable();
    }

    @Override
    public final void disable() {
        super.disable();

        getLocationManager().saveLocations();
    }

    @Override
    public final Map<Class<?>, String> getConfigClassFileMap() {
        return new LinkedHashMap<Class<?>, String>() {{
            put(BukkitLanguage.class, "messages");
            put(BukkitConfig.class, "config");
        }};
    }

    @Override
    public final String getConfigPrefix() {
        return BukkitLanguage.PREFIX.getValue();
    }

    @Override
    public final String getNoPermissionMessage() {
        return BukkitLanguage.NO_PERMISSION.getValue();
    }

    @Override
    public final String getOnlyPlayerMessage() {
        return BukkitLanguage.ONLY_PLAYER.getValue();
    }

    @Override
    protected final CommandManager<?> provideCommandManager() {
        return new BukkitCommandManager(this);
    }

    @Override
    public ControlManager getControlManager() {
        return controlManager;
    }

    public JavaPlugin getJavaPlugin() {
        return javaPlugin;
    }

    public abstract LocationManager getLocationManager();

    public abstract GuiManager getGuiManager();

}
