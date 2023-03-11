package me.davidetw.controlx.spigot;

import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import me.davidetw.controlx.common.platform.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.scheduler.PluginScheduler;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;

import java.nio.file.Path;
import java.util.Collection;

public final class ControlXSpigotPlugin extends BukkitControlXPlugin {

    private final ControlXSpigotBootstrap bootstrap;

    public ControlXSpigotPlugin(ControlXSpigotBootstrap bootstrap) {
        this.bootstrap = bootstrap;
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
