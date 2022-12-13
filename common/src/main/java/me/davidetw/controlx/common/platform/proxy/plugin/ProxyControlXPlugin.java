package me.davidetw.controlx.common.platform.proxy.plugin;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.platform.proxy.commands.ProxyCommandManager;
import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.plugin.AbstractControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;

import java.util.Map;

public abstract class ProxyControlXPlugin extends AbstractControlXPlugin {

    public ProxyControlXPlugin(ControlXBoostrap boostrap) {
        super(boostrap);
    }

    public final Map<Class<?>, String> getConfigClassFileMap() {
        return Map.of(ProxyLanguage.class, "messages");
    }

    public final String getConfigPrefix() {
        return ProxyLanguage.PREFIX.getValue();
    }

    @Override
    public final CommandManager provideCommandManager() {
        return new ProxyCommandManager(getBoostrap());
    }

}
