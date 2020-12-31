package me.davidetw.controlx.bukkit.events;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class PlayerMove implements Listener {

    private final ControlXBukkit instance;

    public PlayerMove(ControlXBukkit instance) {
        this.instance = instance;
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent e){
        Player p = e.getPlayer();
        if (instance.getControlled().containsKey(p.getName())){
            e.setCancelled(true);
        }
    }
}
