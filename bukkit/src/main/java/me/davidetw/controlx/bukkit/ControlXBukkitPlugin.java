package me.davidetw.controlx.bukkit;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import me.davidetw.controlx.common.plugin.AbstractControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.scheduler.PluginScheduler;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;

import java.nio.file.Path;
import java.util.Collection;
import java.util.Map;

public final class ControlXBukkitPlugin extends AbstractControlXPlugin {

    private final ControlXBukkitBootstrap bootstrap;

    public ControlXBukkitPlugin(ControlXBukkitBootstrap bootstrap) {
        this.bootstrap = bootstrap;
    }

    @Override
    protected void setupPlatformType() {

    }

    @Override
    public Map<Class<?>, String> getConfigClassFileMap() {
        return null;
    }

    @Override
    public String getConfigPrefix() {
        return null;
    }

    @Override
    protected CommandManager provideCommandManager() {
        return null;
    }

    @Override
    public ConfigAdapter provideConfigAdapter(Path configFile) {
        return null;
    }

    @Override
    protected void registerCommands() {

    }

    @Override
    protected void registerListeners() {

    }

    @Override
    public ControlXBootstrap getBoostrap() {
        return bootstrap;
    }

    @Override
    public PluginScheduler getScheduler() {
        return null;
    }

    @Override
    public ControlXSenderFactory<?> getSenderFactory() {
        return null;
    }

    @Override
    public ControlXSender getConsoleSender() {
        return null;
    }

    @Override
    public Collection<ControlXSender> getOnlineSenders() {
        return null;
    }

}
