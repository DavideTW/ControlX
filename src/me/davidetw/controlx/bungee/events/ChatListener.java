package me.davidetw.controlx.bungee.events;

import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.utils.Language;
import me.davidetw.controlx.bungee.utils.Utils;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ChatEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

public class ChatListener implements Listener {

    private final ControlUtils controlUtils;

    public ChatListener(ControlUtils controlUtils){
        this.controlUtils = controlUtils;
    }

    @EventHandler
    public void onChat(ChatEvent e){
        if(!e.isCommand()){
            return;
        }

        ProxiedPlayer player = (ProxiedPlayer) e.getSender();
        String playerName = player.getName();

        if (controlUtils.getControlFromHacker(playerName) == null){
            return;
        }

        e.setCancelled(true);
        player.sendMessage(Utils.colorConsolePrefix(Language.NOT_IN_CONTROL));

    }
}
