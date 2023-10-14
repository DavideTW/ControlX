package me.davidetw.controlx.common.proxy.plugin;

import me.davidetw.controlx.common.commands.manager.CommandManager;
import me.davidetw.controlx.common.plugin.AbstractControlXPlugin;
import me.davidetw.controlx.common.proxy.commands.ProxyCommandManager;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.proxy.control.ProxyControlManager;
import me.davidetw.controlx.common.proxy.database.MySQLDatabase;
import me.davidetw.controlx.common.proxy.database.SQLDatabase;
import me.davidetw.controlx.common.proxy.license.License;
import me.davidetw.controlx.common.proxy.plugin.bootstrap.ProxyControlXBootstrap;

import java.util.LinkedHashMap;
import java.util.Map;

public abstract class ProxyControlXPlugin extends AbstractControlXPlugin {

    private final ProxyControlXBootstrap bootstrap;
    private License license;
    private ProxyControlManager controlManager;
    private SQLDatabase database; // TODO: Update: Controllare dove andrebbe il db

    public ProxyControlXPlugin(ProxyControlXBootstrap bootstrap) {
        this.bootstrap = bootstrap;
    }

    @Override
    public final void load() {
        bootstrap.loadMetrics();
        license = new License(this);

        super.load();
    }

    @Override
    public final void enable() {
        if (!license.checkLicense() || !license.checkInfo()) return;

        super.enable();
        controlManager.load();
    }

    @Override
    public final void disable() {
        if (database != null) database.disable();

        super.disable();
    }

    @Override
    public ProxyControlXBootstrap getBoostrap() {
        return bootstrap;
    }

    @Override
    public final Map<Class<?>, String> getConfigClassFileMap() {
        return new LinkedHashMap<>() {{
            put(ProxyLanguage.class, "messages");
            put(ProxyConfig.class, "config");
        }};
    }

    @Override
    public final String getConfigPrefix() {
        return ProxyLanguage.PREFIX.getValue();
    }

    @Override
    public final String getNoPermissionMessage() {
        return ProxyLanguage.NO_PERMISSION.getValue();
    }

    @Override
    public final String getOnlyPlayerMessage() {
        return ProxyLanguage.ONLY_PLAYER.getValue();
    }

    @Override
    public final CommandManager<?> provideCommandManager() {
        return new ProxyCommandManager(this);
    }

    @Override
    public final ProxyControlManager getControlManager() {
        return controlManager;
    }

    public void setControlManager(ProxyControlManager controlManager) {
        this.controlManager = controlManager;
    }

    @Override
    public final void registerHooks() {

    }

    @Override
    public void unregisterHooks() {

    }

    public void setDatabase(SQLDatabase database) {
        this.database = database;
    }

    public final SQLDatabase getDatabase() {
        return database;
    }

}
