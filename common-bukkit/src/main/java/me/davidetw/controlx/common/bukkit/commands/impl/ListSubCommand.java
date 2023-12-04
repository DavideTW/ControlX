package me.davidetw.controlx.common.bukkit.commands.impl;

import me.davidetw.controlx.common.bukkit.config.BukkitLanguage;
import me.davidetw.controlx.common.bukkit.location.ControlLocation;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.bukkit.permission.ControlXBukkitPermission;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.sender.ControlXSender;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import org.bukkit.Location;

import java.util.List;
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
        List<Integer> locationKeys = locationManager.getLocationKeys();

        if (locationKeys.size() == 0) {
            sender.sendMessage(BukkitLanguage.NO_LOCATIONS.getValue());
            return;
        }

        locationKeys.forEach(key -> {
            Optional<ControlLocation> optionalLocation = locationManager.getLocationFromKey(key);
            if (!optionalLocation.isPresent()) return;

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

                String clickActionValue = "";

                if (line.contains("%location-hacker%")) {
                    if (!hackerLocation.isPresent()) return;

                    line = line.replace("%location-hacker%", "CLICK");
                    clickActionValue = "/controlx tp hacker " + key;
                }

                if (line.contains("%location-staffer%")) {
                    if (!stafferLocation.isPresent()) return;

                    line = line.replace("%location-staffer%", "CLICK");
                    clickActionValue = "/controlx tp staffer " + key;
                }

                if (line.contains("%hacker%")) {
                    if (!hackerName.isPresent()) return;

                    line = line.replace("%hacker%", hackerName.get());
                }

                if (line.contains("%staffer%")) {
                    if (!stafferName.isPresent()) return;

                    line = line.replace("%staffer%", stafferName.get());
                }

                line = bootstrap.colorize(line);

                TextComponent message = Component.text(line);
                if (!clickActionValue.isEmpty()) message = message.clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND, clickActionValue));

                sender.sendMessage(message);
            });

        });
    }

}
