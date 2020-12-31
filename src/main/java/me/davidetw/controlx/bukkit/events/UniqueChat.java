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
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (instance.getControlled().containsKey(p.getName())){
                e.getRecipients().remove(p);
            }
            if (instance.getControlled().containsValue(p.getName())){
                e.getRecipients().remove(p);
            }
        }
    }
}
