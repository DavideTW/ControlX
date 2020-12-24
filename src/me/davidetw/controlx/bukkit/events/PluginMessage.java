package me.davidetw.controlx.bukkit.events;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class PluginMessage implements PluginMessageListener {

    @Override
    public void onPluginMessageReceived(String channel, Player player, byte[] bytes) {
        if (!channel.equalsIgnoreCase("controlx:control")){
            return;
        }

        ByteArrayDataInput in = ByteStreams.newDataInput(bytes);
        String[] message = in.readUTF().split(":");
        String staffer = message[0];
        String hacker = message[1];

        Player p = Bukkit.getPlayerExact(staffer);
        Player q = Bukkit.getPlayerExact(hacker);
    }
}
