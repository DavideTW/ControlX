package me.davidetw.controlx.bukkit.events;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class EntityDamageByEntity implements Listener {

    private final ControlXBukkit instance;

    public EntityDamageByEntity(ControlXBukkit instance) {
        this.instance = instance;
    }

    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent e){
        Entity p = e.getEntity();
        Entity q = e.getDamager();
        if (e.getEntity() instanceof Player || e.getDamager() instanceof Player) {
            if (instance.getControlled().contains(p.getName()) || instance.getControlled().contains(q.getName())){
                e.setCancelled(true);
            }
        }
    }
}
