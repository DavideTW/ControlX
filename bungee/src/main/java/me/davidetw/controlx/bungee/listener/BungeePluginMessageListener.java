package me.davidetw.controlx.bungee.listener;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import me.davidetw.controlx.bungee.ControlXBungeePlugin;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

public final class BungeePluginMessageListener implements Listener {

    private final ProxyControlXPlugin plugin;

    public BungeePluginMessageListener(ControlXBungeePlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPluginMessage(PluginMessageEvent event) {
        if (!event.getTag().equalsIgnoreCase("controlx:command")) return;
        if (!(event.getSender() instanceof Server)) return;

        ByteArrayDataInput in = ByteStreams.newDataInput(event.getData());
        String subChannel = in.readUTF();
        if (!subChannel.equalsIgnoreCase("ControlXCommand")) return;

        String message = in.readUTF();

        plugin.getBoostrap().executeConsoleCommand(message);
    }

}
