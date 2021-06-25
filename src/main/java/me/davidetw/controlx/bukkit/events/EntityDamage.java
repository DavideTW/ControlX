package me.davidetw.controlx.bukkit.events;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

public class EntityDamage implements Listener {

    private final ControlXBukkit instance;

    public EntityDamage(ControlXBukkit instance) {
        this.instance = instance;
    }

    @EventHandler
    public void onDamage(EntityDamageEvent e){
        Entity entity = e.getEntity();
        if (entity instanceof Player){
            Player p = (Player) e.getEntity();
            if (instance.getControlled().containsKey(p.getName())){
                e.setCancelled(true);
            }
        }
    }
}
