package me.davidetw.controlx.common.bukkit.commands.impl;

import me.davidetw.controlx.common.bukkit.config.BukkitLanguage;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.bukkit.permission.ControlXBukkitPermission;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.arguments.impl.LiteralCommandArgument;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public final class RemoveSubCommand extends AbstractControlXCommand {

    private final LocationManager locationManager;

    public RemoveSubCommand(BukkitControlXPlugin plugin) {
        super(
                "remove",
                ControlXBukkitPermission.COMMAND_REMOVE,
                "<number>",
                "Remove a location of staffers and hackers",
                false
        );

        this.locationManager = plugin.getLocationManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        String number = args[1];

        locationManager.removeLocation(Integer.parseInt(number));
        sender.sendMessage(BukkitLanguage.LOCATION_REMOVED.getValue()
                .replace("%num%", number));
    }

    @Override
    public List<CommandArgument> getArguments(String[] currentArgs) {
        String number = currentArgs.length >= 2 ? currentArgs[1] : "0";

        List<CommandArgument> commandArguments = new ArrayList<>();
        commandArguments.add(new LiteralCommandArgument(
                false,
                locationManager.getLocationKeys()
                        .stream()
                        .map(String::valueOf)
                        .collect(Collectors.toList()),
                (sender, arg) -> {
                    String message = BukkitLanguage.LOCATION_NOT_FOUND.getValue()
                            .replace("%type%", "")
                            .replace("%num%", number);

                    sender.sendMessage(message);
                }));

        return commandArguments;
    }

    @Override
    public List<String> handleTabComplete(ControlXSender sender, String[] args) {
        if (args.length == 2) {
            List<Integer> suggestions = locationManager.getLocationKeys();

            return suggestions
                    .stream()
                    .map(String::valueOf)
                    .filter(suggestion -> suggestion.toLowerCase().startsWith(args[1].toLowerCase()))
                    .collect(Collectors.toList());
        }

        return super.handleTabComplete(sender, args);
    }
}
