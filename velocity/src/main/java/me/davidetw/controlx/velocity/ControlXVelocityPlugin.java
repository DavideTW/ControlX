package me.davidetw.controlx.velocity;

import com.google.inject.Inject;
import com.velocitypowered.api.command.CommandManager;
import com.velocitypowered.api.command.CommandMeta;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.event.EventManager;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.scheduler.PluginScheduler;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import me.davidetw.controlx.velocity.adapter.VelocityConfigAdapter;
import me.davidetw.controlx.velocity.command.ControlXVelocityCommand;
import me.davidetw.controlx.velocity.factory.VelocitySenderFactory;
import me.davidetw.controlx.velocity.listener.VelocityChatListener;
import me.davidetw.controlx.velocity.listener.VelocityDisconnectListener;
import me.davidetw.controlx.velocity.listener.VelocityPluginMessageListener;
import me.davidetw.controlx.velocity.scheduler.VelocityPluginScheduler;

import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public final class ControlXVelocityPlugin extends ProxyControlXPlugin {

    private final ControlXVelocityBootstrap boostrap;
    private PluginScheduler pluginScheduler;
    private ControlXSenderFactory<CommandSource> senderFactory;

    @Inject
    public ControlXVelocityPlugin(ControlXVelocityBootstrap boostrap) {
        super(boostrap);
        this.boostrap = boostrap;
    }

    @Override
    public ControlXVelocityBootstrap getBoostrap() {
        return boostrap;
    }

    @Override
    public PluginScheduler getScheduler() {
        return pluginScheduler;
    }

    @Override
    public ControlXSender getConsoleSender() {
        return getSenderFactory().getSender(getProxy().getConsoleCommandSource());
    }

    @Override
    public Collection<ControlXSender> getOnlineSenders() {
        List<ControlXSender> collect = getProxy().getAllPlayers()
                .stream()
                .map(player -> getSenderFactory().getSender(player))
                .collect(Collectors.toList());

        collect.add(getConsoleSender());

        return collect;
    }

    @Override
    public ConfigAdapter provideConfigAdapter(Path configFile) {
        return new VelocityConfigAdapter(configFile);
    }

    @Override
    protected void setupManagers() {
        pluginScheduler = new VelocityPluginScheduler(boostrap);
        senderFactory = new VelocitySenderFactory(this);
    }

    @Override
    public void registerCommands() {
        CommandManager commandManager = getProxy().getCommandManager();

        getCommandManager().getCommands().forEach(command -> {
            String commandName = command.getName();

            CommandMeta meta = commandManager
                    .metaBuilder(commandName)
                    .aliases(command.getAliases().toArray(new String[0]))
                    .build();

            commandManager.register(meta, new ControlXVelocityCommand(this, commandName));
        });
    }

    @Override
    public void registerListeners() {
        EventManager eventManager = getProxy().getEventManager();

        if (ProxyConfig.CONTROL_COMMANDS_DISABLED.getValue())
            eventManager.register(boostrap, new VelocityChatListener(this));

        eventManager.register(boostrap, new VelocityPluginMessageListener(this));
        eventManager.register(boostrap, new VelocityDisconnectListener(this));
    }

    @Override
    public void registerChannels() {
        getProxy().getChannelRegistrar().register(MinecraftChannelIdentifier.from("controlx:command"));
    }

    @Override
    public void unregisterChannels() {
        getProxy().getChannelRegistrar().unregister(MinecraftChannelIdentifier.from("controlx:command"));
    }

    @Override
    public ControlXSenderFactory<CommandSource> getSenderFactory() {
        return senderFactory;
    }

    public ProxyServer getProxy() {
        return boostrap.getProxy();
    }

}
