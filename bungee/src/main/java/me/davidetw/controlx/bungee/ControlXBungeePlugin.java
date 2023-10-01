package me.davidetw.controlx.bungee;

import me.davidetw.controlx.bungee.factory.BungeeSenderFactory;
import me.davidetw.controlx.bungee.listener.BungeeChatListener;
import me.davidetw.controlx.bungee.listener.BungeeDisconnectListener;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.scheduler.PluginScheduler;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.bungee.adapter.BungeeConfigAdapter;
import me.davidetw.controlx.bungee.command.ControlXBungeeCommand;
import me.davidetw.controlx.bungee.listener.BungeePluginMessageListener;
import me.davidetw.controlx.bungee.scheduler.BungeePluginScheduler;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.PluginManager;

import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public final class ControlXBungeePlugin extends ProxyControlXPlugin {

    private final ControlXBungeeBootstrap boostrap;
    private PluginScheduler pluginScheduler;
    private ControlXSenderFactory<CommandSender> senderFactory;

    public ControlXBungeePlugin(ControlXBungeeBootstrap boostrap) {
        super(boostrap);
        this.boostrap = boostrap;
    }

    @Override
    public ControlXBungeeBootstrap getBoostrap() {
        return boostrap;
    }

    @Override
    public PluginScheduler getScheduler() {
        return pluginScheduler;
    }

    @Override
    public ControlXSender getConsoleSender() {
        return getSenderFactory().getSender(getProxy().getConsole());
    }

    @Override
    public Collection<ControlXSender> getOnlineSenders() {
        List<ControlXSender> collect = getProxy().getPlayers()
                .stream()
                .map(player -> getSenderFactory().getSender(player))
                .collect(Collectors.toList());

        collect.add(getConsoleSender());

        return collect;
    }

    @Override
    public ConfigAdapter provideConfigAdapter(Path configFile) {
        return new BungeeConfigAdapter(configFile);
    }

    @Override
    protected void setupManagers() {
        pluginScheduler = new BungeePluginScheduler(boostrap);
        senderFactory = new BungeeSenderFactory(this);
    }

    @Override
    public void registerCommands() {
        PluginManager pluginManager = getProxy().getPluginManager();

        getCommandManager().getCommands().forEach(command -> {
            String commandName = command.getName();

            pluginManager.registerCommand(boostrap, new ControlXBungeeCommand(this, commandName, command.getAliases()));
        });
    }

    @Override
    public void registerListeners() {
        PluginManager eventManager = getProxy().getPluginManager();

        if (ProxyConfig.CONTROL_COMMANDS_DISABLED.getValue())
            eventManager.registerListener(boostrap, new BungeePluginMessageListener(this));

        eventManager.registerListener(boostrap, new BungeeChatListener(this));
        eventManager.registerListener(boostrap, new BungeeDisconnectListener(this));
    }

    @Override
    public void registerChannels() {
        getProxy().registerChannel("controlx:control");
        getProxy().registerChannel("controlx:finish");
        getProxy().registerChannel("controlx:command");
    }

    @Override
    public void unregisterChannels() {
        getProxy().unregisterChannel("controlx:control");
        getProxy().unregisterChannel("controlx:finish");
        getProxy().unregisterChannel("controlx:command");
    }

    @Override
    public ControlXSenderFactory<CommandSender> getSenderFactory() {
        return senderFactory;
    }

    public ProxyServer getProxy() {
        return boostrap.getProxy();
    }

}
