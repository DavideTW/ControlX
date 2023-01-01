package me.davidetw.controlx.velocity;

import com.google.inject.Inject;
import com.velocitypowered.api.command.CommandSource;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import me.davidetw.controlx.common.platform.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.scheduler.PluginScheduler;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import org.bstats.velocity.Metrics;

import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public final class ControlXVelocityPlugin extends ProxyControlXPlugin {

    private final ControlXVelocityBoostrap boostrap;
    private final Metrics.Factory metricsFactory;

    @Inject
    public ControlXVelocityPlugin(ControlXVelocityBoostrap boostrap) {
        this.boostrap = boostrap;
        this.metricsFactory = boostrap.getMetricsFactory();
    }

    @Override
    public ControlXVelocityBoostrap getBoostrap() {
        return boostrap;
    }

    @Override
    public PluginScheduler getScheduler() {
        return null;
    }

    @Override
    public Collection<ControlXSender> getOnlineSenders() {
        List<ControlXSender> collect = getBoostrap().getProxy().getAllPlayers()
                .stream()
                .map(p -> getSenderFactory().wrap(p.getUsername()))
                .collect(Collectors.toList());

        collect.add(getConsoleSender());

        return collect;
    }

    @Override
    public void loadMetrics() {
        // TODO: Tutto sto giro di merda per loaddare delle metrics? serius?
        int pluginId = 1234; // TODO: Cambiare id
        metricsFactory.make(this, pluginId);
    }

    @Override
    public ConfigAdapter provideConfigAdapter(File configFile) {
        return null; // TODO:
    }

    @Override
    public ControlXSenderFactory<CommandSource> provideSenderFactory() {
        return null; // TODO:
    }

    @Override
    public void registerCommands() {

    }

    @Override
    public void registerListeners() {

    }
}
