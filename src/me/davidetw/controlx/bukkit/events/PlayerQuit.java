package me.davidetw.controlx.bukkit.events;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerQuit implements Listener {

    private final ControlXBukkit instance;

    public PlayerQuit(ControlXBukkit instance) {
        this.instance = instance;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent e){
        Player p = e.getPlayer();
        instance.getControlled().remove(p.getName());
        instance.getControlledClick().remove(p.getName());
    }
}
