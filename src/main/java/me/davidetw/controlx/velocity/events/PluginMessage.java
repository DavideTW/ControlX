package me.davidetw.controlx.velocity.events;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.PluginMessageEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ServerConnection;
import me.davidetw.controlx.velocity.ControlXVelocity;

public class PluginMessage {

    private final ControlXVelocity instance;

    public PluginMessage(ControlXVelocity instance) {
        this.instance = instance;
    }

    @Subscribe
    public void onPluginMessage(PluginMessageEvent event) {
        if (!event.getIdentifier().getId().equalsIgnoreCase("controlx:command")) {
            return;
        }

        if (!(event.getSource() instanceof ServerConnection))
            return;

        ByteArrayDataInput in = ByteStreams.newDataInput(event.getData());
        String subChannel = in.readUTF();
        if (subChannel.equalsIgnoreCase( "ControlXCommand")) {
            String message = in.readUTF();

            instance.getServer().getCommandManager().executeAsync(instance.getServer().getConsoleCommandSource(),message);
        }
    }
}
