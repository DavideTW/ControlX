package me.davidetw.controlx.common.bukkit.commands.impl;

import me.davidetw.controlx.common.bukkit.location.ControlLocation;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.bukkit.permission.ControlXBukkitPermission;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.sender.ControlXSender;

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

            // TODO: Spostare su config

            ControlLocation location = optionalLocation.get();
            String validStatus = location.isValid() ? "&aValid" : "&cNot valid";
            String freeStatus = location.isFree() ? "&aFree" : "&cNot free";

            sender.sendMessage(bootstrap.colorize("&7- &e" + key + " " + validStatus + " &7- " + freeStatus));

            location.getHackerLocation().ifPresent(hackerLocation -> {
                String serializedLocation = locationManager.serializeLocation(hackerLocation);

                sender.sendMessage(bootstrap.colorize("&eHacker Location: &7" + serializedLocation));
            });

            location.getStafferLocation().ifPresent(stafferLocation -> {
                String serializedLocation = locationManager.serializeLocation(stafferLocation);

                sender.sendMessage(bootstrap.colorize("&eStaffer Location: &7" + serializedLocation));
            });

            if (location.isValid() && !location.isFree()) {

                sender.sendMessage(bootstrap.colorize("&eStaffer: &7" + location.getStafferName().get()));
                sender.sendMessage(bootstrap.colorize("&eHacker: &7" + location.getHackerName().get()));
            }

        });
    }

}
