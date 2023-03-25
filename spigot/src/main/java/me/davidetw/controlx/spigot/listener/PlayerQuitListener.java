package me.davidetw.controlx.spigot.listener;

import me.davidetw.controlx.common.bukkit.listener.BukkitControlXListener;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.control.ControlManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;

public final class PlayerQuitListener extends BukkitControlXListener {

    private final ControlManager controlManager;

    public PlayerQuitListener(BukkitControlXPlugin plugin) {
        super(plugin.getJavaPlugin());

        this.controlManager = plugin.getControlManager();
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        String playerName = event.getPlayer().getName();

        controlManager.getControlFromPlayer(playerName).ifPresent(controlManager::removeCurrentControl);
    }

}
