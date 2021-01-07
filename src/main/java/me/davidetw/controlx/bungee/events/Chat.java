package me.davidetw.controlx.bungee.events;

import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.Utils;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ChatEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

import java.util.List;

public class Chat implements Listener {

    private final FileManager fileManager;
    private final ControlUtils controlUtils;

    public Chat(FileManager fileManager, ControlUtils controlUtils){
        this.fileManager = fileManager;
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

        if (containsIgnoreCase(fileManager.getConfig().getStringList("command-whilitest"),e.getMessage())){
            return;
        }

        e.setCancelled(true);
        player.sendMessage(Utils.colorConsolePrefix(Language.NOT_IN_CONTROL));

    }

    private boolean containsIgnoreCase(List<String> list, String s) {
        for(String string : list){
            if (string.equalsIgnoreCase(s)){
                return true;
            }
        }
        return false;
    }
}
