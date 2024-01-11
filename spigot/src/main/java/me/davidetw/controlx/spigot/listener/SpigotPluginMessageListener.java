package me.davidetw.controlx.spigot.listener;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import me.davidetw.controlx.common.bukkit.config.BukkitConfig;
import me.davidetw.controlx.common.bukkit.gui.GuiManager;
import me.davidetw.controlx.common.bukkit.location.ControlLocation;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.control.ControlManager;
import me.davidetw.controlx.common.plugin.ControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

public final class SpigotPluginMessageListener implements PluginMessageListener {

    private final ControlXPlugin plugin;
    private final ControlXBootstrap bootstrap;
    private final LocationManager locationManager;
    private final ControlManager controlManager;
    private final GuiManager guiManager;

    public SpigotPluginMessageListener(BukkitControlXPlugin plugin) {
        this.plugin = plugin;
        this.bootstrap = plugin.getBoostrap();
        this.locationManager = plugin.getLocationManager();
        this.controlManager = plugin.getControlManager();
        this.guiManager = plugin.getGuiManager();
    }

    @Override
    public void onPluginMessageReceived(String channel, Player player, byte[] bytes) {
        boolean isControl = channel.equalsIgnoreCase("controlx:control");
        if (!isControl && !channel.equalsIgnoreCase("controlx:finish")) return;

        ByteArrayDataInput in = ByteStreams.newDataInput(bytes);
        String[] message = in.readUTF().split(":");
        String stafferName = message[0];
        String hackerName = message[1];

        if (isControl) {
            plugin.getScheduler().later(() -> {
                Player staffer = Bukkit.getPlayerExact(stafferName);
                Player hacker = Bukkit.getPlayerExact(hackerName);

                if (staffer == null || hacker == null) {
                    Logger logger = bootstrap.getPluginLogger();

                    logger.warning("&cError while finding a player from the control... is the two players allowed to connect to server?");
                    logger.warning("&cCheck whitelist, plugin conflict, server version etc.");
                    return;
                }

                Optional<ControlLocation> firstFree = locationManager.getFirstLocationFree();
                firstFree.ifPresent(location -> location.teleportPlayers(staffer, hacker));

                if (!firstFree.isPresent()) {
                    bootstrap.sendConsoleMessage("&cError while teleporting players... are the locations set & valid?");
                }


                controlManager.addCurrentControl(stafferName, hackerName);

                if (BukkitConfig.ENABLE_GUI.getValue()) {
                    guiManager.openGui(hacker);
                }

            }, BukkitConfig.TASK_DELAY.getValue() * 20, TimeUnit.SECONDS);
        } else {
            controlManager.getControlFromPlayer(hackerName).ifPresent(controlManager::removeCurrentControl);
            locationManager.getPlayerLocation(hackerName).ifPresent(controlLocation -> controlLocation.setFree(true));

            if (BukkitConfig.ENABLE_GUI.getValue() && !guiManager.hasClickedPlayer(hackerName)) {
                Player hacker = Bukkit.getPlayer(hackerName);
                if (hacker == null || !hacker.isOnline()) return;

                hacker.closeInventory();
            }
        }

    }

}
