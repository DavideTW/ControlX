package me.davidetw.controlx.common.bukkit.commands.impl;

import me.davidetw.controlx.common.bukkit.config.BukkitLanguage;
import me.davidetw.controlx.common.bukkit.location.ControlLocation;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.bukkit.permission.ControlXBukkitPermission;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.sender.ControlXSender;
import org.bukkit.Location;

import java.util.Optional;

public final class ListSubCommand extends AbstractControlXCommand {

    private final ControlXBootstrap bootstrap;
    private final LocationManager locationManager;

    public ListSubCommand(BukkitControlXPlugin plugin) {
        super(
                "list",
                ControlXBukkitPermission.COMMAND_LIST,
                "",
                "See the list of locations",
                false
        );

        this.bootstrap = plugin.getBoostrap();
        this.locationManager = plugin.getLocationManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        locationManager.getLocationKeys().forEach(key -> {
            Optional<ControlLocation> optionalLocation = locationManager.getLocationFromKey(key);
            if (optionalLocation.isEmpty()) return;

            ControlLocation location = optionalLocation.get();

            String validStatus = location.isValid() ? "&aValid" : "&cNot valid";
            String freeStatus = location.isFree() ? "&aFree" : "&cNot free";

            Optional<Location> hackerLocation = location.getHackerLocation();
            Optional<Location> stafferLocation = location.getStafferLocation();

            Optional<String> stafferName = location.getStafferName();
            Optional<String> hackerName = location.getHackerName();

            BukkitLanguage.LOCATION_LIST.getValue().forEach(line -> {
                line = line.replace("%key%", String.valueOf(key));
                line = line.replace("%valid%", validStatus);
                line = line.replace("%free%", freeStatus);

                if (line.contains("%location-hacker%")) {
                    if (hackerLocation.isEmpty()) return;

                    line = line.replace("%location-hacker%", locationManager.serializeLocation(hackerLocation.get()));
                }

                if (line.contains("%location-staffer%")) {
                    if (stafferLocation.isEmpty()) return;

                    line = line.replace("%location-staffer%", locationManager.serializeLocation(stafferLocation.get()));
                }

                if (line.contains("%hacker%")) {
                    if (hackerName.isEmpty()) return;

                    line = line.replace("%hacker%", hackerName.get());
                }

                if (line.contains("%staffer%")) {
                    if (stafferName.isEmpty()) return;

                    line = line.replace("%staffer%", stafferName.get());
                }

                sender.sendMessage(bootstrap.colorize(line));
            });

        });
    }

}
