package me.davidetw.controlx.spigot.listener;

import me.davidetw.controlx.common.bukkit.config.BukkitConfig;
import me.davidetw.controlx.common.bukkit.listener.BukkitControlXListener;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.control.ControlManager;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public final class EntityDamageByEntityListener extends BukkitControlXListener {

    private final ControlManager controlManager;

    public EntityDamageByEntityListener(BukkitControlXPlugin plugin) {
        super(plugin.getJavaPlugin(), BukkitConfig.CANCEL_DAMAGE_BY_ENTITY_EVENT);

        this.controlManager = plugin.getControlManager();
    }

    @EventHandler
    public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
        Entity entity = event.getEntity();
        Entity damager = event.getDamager();

        if (!(entity instanceof Player) && !(damager instanceof Player)) return;

        if (!controlManager.isUnderControl(entity.getName()) && !controlManager.isUnderControl(damager.getName())) return;

        event.setCancelled(true);
    }

}
