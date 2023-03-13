package me.davidetw.controlx.spigot.listener;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import me.davidetw.controlx.common.platform.bukkit.location.LocationManager;
import me.davidetw.controlx.common.platform.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.plugin.ControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.platform.bukkit.location.ControlLocation;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

public final class SpigotPluginMessageListener implements PluginMessageListener {

    private final ControlXPlugin plugin;
    private final ControlXBootstrap bootstrap;
    private final LocationManager locationManager;

    public SpigotPluginMessageListener(BukkitControlXPlugin plugin) {
        this.plugin = plugin;
        this.bootstrap = plugin.getBoostrap();
        this.locationManager = plugin.getLocationManager();
    }

    @Override
    public void onPluginMessageReceived(String channel, Player player, byte[] bytes) {
        boolean isControl = channel.equalsIgnoreCase("controlx.control");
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
                    bootstrap.sendConsoleMessage(
                            "&cError while finding a player from the control... is the two players allowed to connect to server?",
                            "&cCheck whitelist, plugin conflict, server version etc."
                    );
                    return;
                }

                Optional<ControlLocation> firstFree = locationManager.getFirstLocationFree();

                if (firstFree.isPresent()) {
                    firstFree.get().teleportPlayers(staffer, hacker);
                } else {
                    Bukkit.getConsoleSender().sendMessage("&cError while teleporting players... is the location set?");
                }

                /*if (Language.GUI_HACKER) {
                    Utils.createGui(hacker, "hackerName", fileManager);
                    instance.getControlledClick().put(hackerName, false);
                }*/

                // instance.getControlled().put(hacker.getName(), staffer.getName());

            }, 5 * 20 * 1000, TimeUnit.MILLISECONDS); // TODO: Config
        } else {
            Player staffer = Bukkit.getPlayerExact(stafferName);

            // instance.getControlled().remove(hackerName);
            // instance.getControlledClick().remove(hackerName);

            if (staffer == null || !staffer.isOnline()) return;

            Optional<ControlLocation> locationPlayer = locationManager.getPlayerLocation(staffer.getName());
            locationPlayer.ifPresent(controlLocation -> controlLocation.setFree(true));
        }

    }

}
