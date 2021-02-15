package me.davidetw.controlx.bungee.events;

import me.davidetw.controlx.bungee.ControlXBungee;
import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.Utils;

import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ChatEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

import java.util.List;

public class Chat implements Listener {

    private final ControlUtils controlUtils;

    public Chat(ControlXBungee instance){
        this.controlUtils = instance.getControlUtils();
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

        if (startWith(Language.COMMAND_WHITELIST,e.getMessage())){
            return;
        }

        e.setCancelled(true);
        player.sendMessage(Utils.colorConsolePrefix(Language.NOT_IN_CONTROL));

    }

    private boolean startWith(List<String> list, String s) {
        for(String string : list){
            if (s.toLowerCase().startsWith(string.toLowerCase())){
                return true;
            }
        }
        return false;
    }
}
