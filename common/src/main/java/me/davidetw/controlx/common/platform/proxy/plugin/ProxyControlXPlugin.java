package me.davidetw.controlx.common.platform.proxy.plugin;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.platform.proxy.commands.ProxyCommandManager;
import me.davidetw.controlx.common.platform.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.platform.proxy.control.BaseControlManager;
import me.davidetw.controlx.common.platform.proxy.control.ControlManager;
import me.davidetw.controlx.common.plugin.AbstractControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;

import java.util.HashMap;
import java.util.Map;

public abstract class ProxyControlXPlugin extends AbstractControlXPlugin {

    private ControlManager controlManager;

    public ProxyControlXPlugin(ControlXBoostrap boostrap) {
        super(boostrap);
    }

    @Override
    public final void loadPlatform() {
        controlManager = new BaseControlManager();
    }

    public final Map<Class<?>, String> getConfigClassFileMap() {
        return new HashMap<>() {{
            put(ProxyLanguage.class, "messages");
            put(ProxyConfig.class, "config");
        }};
    }

    public final String getConfigPrefix() {
        return ProxyLanguage.PREFIX.getValue();
    }

    @Override
    public final CommandManager provideCommandManager() {
        return new ProxyCommandManager(this);
    }

    public ControlManager getControlManager() {
        return controlManager;
    }
}
