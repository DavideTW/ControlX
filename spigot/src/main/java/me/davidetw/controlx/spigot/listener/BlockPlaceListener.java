package me.davidetw.controlx.spigot.listener;

import me.davidetw.controlx.common.bukkit.config.BukkitConfig;
import me.davidetw.controlx.common.bukkit.listener.BukkitControlXListener;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.control.ControlManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;

public final class BlockPlaceListener extends BukkitControlXListener {

    private final ControlManager controlManager;

    public BlockPlaceListener(BukkitControlXPlugin plugin) {
        super(plugin.getJavaPlugin(), BukkitConfig.CANCEL_PLACE_EVENT);

        this.controlManager = plugin.getControlManager();
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event){
        String name = event.getPlayer().getName();
        if (!controlManager.isUnderControl(name)) return;

        event.setCancelled(true);
    }

}
