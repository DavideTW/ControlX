package me.davidetw.controlx.common.bukkit.commands.impl;

import me.davidetw.controlx.common.bukkit.config.BukkitLanguage;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.abstraction.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.impl.arguments.PositiveIntegerCommandArgument;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;

public final class RemoveSubCommand extends AbstractControlXCommand {

    private final LocationManager locationManager;

    public RemoveSubCommand(BukkitControlXPlugin plugin) {
        super("remove", "controlx.remove", "<number>", "Remove a location of staffers and hackers", false);

        this.locationManager = plugin.getLocationManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        String number = args[1];

        int locationPos = Integer.parseInt(number);
        if (!locationManager.isLocationKey(locationPos)) {
            sender.sendMessage(BukkitLanguage.LOCATION_NOT_FOUND.getValue()
                    .replace("%type%", "")
                    .replace("%num%", number)
            );
            return;
        }

        locationManager.removeLocation(locationPos);
        sender.sendMessage(BukkitLanguage.LOCATION_REMOVED.getValue()
                .replace("%num%", number)
        );
    }

    @Override
    public List<CommandArgument> getCommandArguments() {
        return List.of(new PositiveIntegerCommandArgument(true, (sender, arg) -> {
            String message = BukkitLanguage.NOT_A_NUMBER.getValue().replace("%string%", arg);

            sender.sendMessage(message);
        }));
    }

}
