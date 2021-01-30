package me.davidetw.controlx.bukkit.events;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class UniqueChat implements Listener {

    private final ControlXBukkit instance;

    public UniqueChat(ControlXBukkit instance) {
        this.instance = instance;
    }

    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent e){
        for(String s : instance.getControlled().keySet()){
            e.getRecipients().remove(Bukkit.getPlayer(s));
        }
        for(String s : instance.getControlled().values()){
            Player p = Bukkit.getPlayer(s);
            if (p != null){
                e.getRecipients().remove(p);
            }
        }
    }
}
