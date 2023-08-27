package me.davidetw.controlx.spigot.listener;

import me.davidetw.controlx.common.bukkit.config.BukkitConfig;
import me.davidetw.controlx.common.bukkit.listener.BukkitControlXListener;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.control.ControlManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.BlockBreakEvent;

public final class BlockBreakListener extends BukkitControlXListener {

    private final ControlManager controlManager;

    public BlockBreakListener(BukkitControlXPlugin plugin) {
        super(plugin.getJavaPlugin(), BukkitConfig.CANCEL_BREAK_EVENT);

        this.controlManager = plugin.getControlManager();
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        String name = event.getPlayer().getName();
        if (!controlManager.isUnderControl(name)) return;

        event.setCancelled(true);
    }

}
