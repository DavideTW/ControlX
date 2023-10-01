package me.davidetw.controlx.spigot.listener;

import me.davidetw.controlx.common.bukkit.listener.BukkitControlXListener;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.control.ControlManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;

public final class PlayerQuitListener extends BukkitControlXListener {

    private final ControlManager controlManager;
    private final LocationManager locationManager;

    public PlayerQuitListener(BukkitControlXPlugin plugin) {
        super(plugin.getJavaPlugin());

        this.controlManager = plugin.getControlManager();
        this.locationManager = plugin.getLocationManager();
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        String playerName = event.getPlayer().getName();

        // TODO: Update: Vedere che fare se lo staffer quitta

        controlManager.getControlFromPlayer(playerName).ifPresent(controlManager::removeCurrentControl);
        controlManager.getControlFromStaffer(playerName).ifPresent(controlManager::removeCurrentControl);

        locationManager.getPlayerLocation(playerName).ifPresent(controlLocation -> controlLocation.setFree(true));
    }

}
