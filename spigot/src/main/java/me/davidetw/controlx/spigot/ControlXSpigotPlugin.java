package me.davidetw.controlx.spigot;

import me.davidetw.controlx.common.bukkit.gui.GuiManager;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import me.davidetw.controlx.common.scheduler.PluginScheduler;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import me.davidetw.controlx.spigot.adapter.SpigotConfigAdapter;
import me.davidetw.controlx.spigot.command.ControlXSpigotCommand;
import me.davidetw.controlx.spigot.factory.SpigotSenderFactory;
import me.davidetw.controlx.spigot.gui.SpigotGuiManager;
import me.davidetw.controlx.spigot.hooks.ControlXPlaceholder;
import me.davidetw.controlx.spigot.listener.*;
import me.davidetw.controlx.spigot.location.SpigotLocationManager;
import me.davidetw.controlx.spigot.scheduler.SpigotPluginScheduler;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.messaging.Messenger;

import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public final class ControlXSpigotPlugin extends BukkitControlXPlugin {

    private final ControlXSpigotBootstrap bootstrap;
    private SpigotSenderFactory senderFactory;
    private SpigotPluginScheduler pluginScheduler;
    private LocationManager locationManager;
    private GuiManager guiManager;

    private ControlXPlaceholder placeholder;

    public ControlXSpigotPlugin(ControlXSpigotBootstrap bootstrap) {
        super(bootstrap);
        this.bootstrap = bootstrap;
    }

    @Override
    public ConfigAdapter provideConfigAdapter(Path configFile) {
        return new SpigotConfigAdapter(configFile);
    }

    @Override
    protected void setupManagers() {
        this.pluginScheduler = new SpigotPluginScheduler(this);
        this.senderFactory = new SpigotSenderFactory(this);

        this.locationManager = new SpigotLocationManager(this);
        this.guiManager = new SpigotGuiManager(this);
    }

    @Override
    protected void registerCommands() {
        getCommandManager().getCommands().forEach(command ->
                bootstrap.getCommand(command.getName()).setExecutor(new ControlXSpigotCommand(this))
        );
    }

    @Override
    public void registerListeners() {
        HandlerList.unregisterAll(bootstrap);

        // TODO: Update: Cancellare eventi anche di staffer?

        new BlockBreakListener(this);
        new BlockPlaceListener(this);
        new EntityDamageByEntityListener(this);
        new EntityDamageListener(this);
        new PlayerDropItemListener(this);
        new PlayerMoveListener(this);
        new PlayerQuitListener(this);
        new PlayerChatListener(this);
        new InventoryListener(this);
        new PlayerFoodListener(this);
    }

    @Override
    public void registerChannels() {
        Messenger messenger = bootstrap.getServer().getMessenger();
        SpigotPluginMessageListener messageListener = new SpigotPluginMessageListener(this);

        messenger.registerIncomingPluginChannel(bootstrap, "controlx:control", messageListener);
        messenger.registerIncomingPluginChannel(bootstrap, "controlx:finish", messageListener);
        messenger.registerOutgoingPluginChannel(bootstrap, "controlx:command");
    }

    @Override
    public void registerHooks() {
        if (isPlaceholderEnabled()) {
            placeholder = new ControlXPlaceholder(this);
            placeholder.register();
        }
    }

    @Override
    public void unregisterChannels() {
        Messenger messenger = bootstrap.getServer().getMessenger();

        messenger.unregisterIncomingPluginChannel(bootstrap, "controlx:control");
        messenger.unregisterIncomingPluginChannel(bootstrap, "controlx:finish");
        messenger.unregisterOutgoingPluginChannel(bootstrap, "controlx:command");
    }

    @Override
    public void unregisterHooks() {
        if (placeholder != null) placeholder.unregister();
    }

    public boolean isPlaceholderEnabled() {
        return Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
    }

    @Override
    public ControlXSpigotBootstrap getBoostrap() {
        return bootstrap;
    }

    @Override
    public PluginScheduler getScheduler() {
        return pluginScheduler;
    }

    @Override
    public ControlXSenderFactory<CommandSender> getSenderFactory() {
        return senderFactory;
    }

    @Override
    public ControlXSender getConsoleSender() {
        return getSenderFactory().getSender(Bukkit.getConsoleSender());
    }

    @Override
    public Collection<ControlXSender> getOnlineSenders() {
        List<ControlXSender> collect = Bukkit.getOnlinePlayers()
                .stream()
                .map(player -> getSenderFactory().getSender(player))
                .collect(Collectors.toList());

        collect.add(getConsoleSender());

        return collect;
    }

    @Override
    public LocationManager getLocationManager() {
        return locationManager;
    }

    @Override
    public GuiManager getGuiManager() {
        return guiManager;
    }

}
