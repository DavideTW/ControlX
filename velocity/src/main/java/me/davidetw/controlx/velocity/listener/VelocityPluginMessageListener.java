package me.davidetw.controlx.velocity.listener;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.PluginMessageEvent;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.ServerConnection;
import me.davidetw.controlx.velocity.ControlXVelocityPlugin;

public final class VelocityPluginMessageListener {

    private final ProxyServer proxy;

    public VelocityPluginMessageListener(ControlXVelocityPlugin plugin) {
        this.proxy = plugin.getProxy();
    }

    @Subscribe
    public void onPluginMessage(PluginMessageEvent event) {
        if (!event.getIdentifier().getId().equalsIgnoreCase("controlx:command")) return;
        if (!(event.getSource() instanceof ServerConnection)) return;

        ByteArrayDataInput in = ByteStreams.newDataInput(event.getData());
        String subChannel = in.readUTF();
        if (!subChannel.equalsIgnoreCase("ControlXCommand")) return;

        String message = in.readUTF();

        proxy.getCommandManager().executeAsync(proxy.getConsoleCommandSource(), message);
    }

}
