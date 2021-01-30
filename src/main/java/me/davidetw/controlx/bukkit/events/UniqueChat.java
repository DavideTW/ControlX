package me.davidetw.controlx.bukkit.events;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import me.davidetw.controlx.bukkit.utils.Utils;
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
            if (!s.equals(e.getPlayer().getName())){
                e.getRecipients().remove(Bukkit.getPlayer(s));
            }
        }
        for(String s : instance.getControlled().values()){
            Player p = Bukkit.getPlayer(s);
            if (p != null){
                if (!s.equals(e.getPlayer().getName())) {
                    e.getRecipients().remove(p);
                }
            }
        }
        if (instance.getControlled().containsKey(e.getPlayer().getName())){
            e.getRecipients().add(Bukkit.getPlayerExact(instance.getControlled().get(e.getPlayer().getName())));
        }
        if (instance.getControlled().containsValue(e.getPlayer().getName())){
            e.getRecipients().add(Bukkit.getPlayerExact(Utils.getKeyFromValue(instance.getControlled(),e.getPlayer().getName())));
        }
    }
}
