package me.davidetw.controlx.spigot.listener;

import me.davidetw.controlx.common.bukkit.config.BukkitConfig;
import me.davidetw.controlx.common.bukkit.listener.BukkitControlXListener;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.control.ControlManager;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.FoodLevelChangeEvent;

public class PlayerFoodListener extends BukkitControlXListener {

    private final ControlManager controlManager;

    public PlayerFoodListener(BukkitControlXPlugin plugin) {
        super(plugin.getJavaPlugin(), BukkitConfig.CANCEL_FOOD_LEVEL_EVENT);

        this.controlManager = plugin.getControlManager();
    }

    @EventHandler
    public void onFoodLevelChange(FoodLevelChangeEvent event) {
        HumanEntity entity = event.getEntity();

        if (!(entity instanceof Player)) return;
        if (!controlManager.isUnderControl(entity.getName())) return;

        event.setCancelled(true);
    }

}
