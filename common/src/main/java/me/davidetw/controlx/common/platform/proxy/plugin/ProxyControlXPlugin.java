package me.davidetw.controlx.common.platform.proxy.plugin;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.platform.proxy.commands.ProxyCommandManager;
import me.davidetw.controlx.common.platform.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.platform.proxy.control.BaseControlManager;
import me.davidetw.controlx.common.platform.proxy.control.ControlManager;
import me.davidetw.controlx.common.platform.proxy.license.License;
import me.davidetw.controlx.common.platform.proxy.plugin.bootstrap.ProxyControlXBootstrap;
import me.davidetw.controlx.common.plugin.AbstractControlXPlugin;

import java.util.LinkedHashMap;
import java.util.Map;

public abstract class ProxyControlXPlugin extends AbstractControlXPlugin {

    private final ProxyControlXBootstrap bootstrap;
    private License license;
    private ControlManager controlManager;

    public ProxyControlXPlugin(ProxyControlXBootstrap bootstrap) {
        this.bootstrap = bootstrap;
    }

    @Override
    public final void load() {
        getBoostrap().loadMetrics();
        license = new License(this);

        super.load();
    }

    @Override
    public final void enable() {
        if (!license.checkLicense() && license.checkInfo()) return;

        controlManager = new BaseControlManager(getBoostrap());
        super.enable();
    }

    @Override
    public final void disable() {
        super.disable();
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
    public final CommandManager<?> provideCommandManager() {
        return new ProxyCommandManager(this);
    }

    @Override
    public ProxyControlXBootstrap getBoostrap() {
        return bootstrap;
    }

    public final ControlManager getControlManager() {
        return controlManager;
    }

}
