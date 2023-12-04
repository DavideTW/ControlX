package me.davidetw.controlx.common.bukkit.commands.impl;

import me.davidetw.controlx.common.bukkit.config.BukkitLanguage;
import me.davidetw.controlx.common.bukkit.location.ControlLocation;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.bukkit.permission.ControlXBukkitPermission;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.arguments.impl.LiteralCommandArgument;
import me.davidetw.controlx.common.commands.arguments.impl.PositiveIntegerCommandArgument;
import me.davidetw.controlx.common.commands.manager.CommandManager;
import me.davidetw.controlx.common.sender.ControlXSender;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class TeleportSubCommand extends AbstractControlXCommand {

    private final CommandManager<?> commandManager;
    private final LocationManager locationManager;

    public TeleportSubCommand(BukkitControlXPlugin plugin) {
        super(
                "tp",
                ControlXBukkitPermission.COMMAND_TP,
                "hacker/staffer <number>",
                "Tp to a location of hackers/staffers",
                true
        );

        this.commandManager = plugin.getCommandManager();
        this.locationManager = plugin.getLocationManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        String number = (args.length == 3) ? args[2] : "1";
        int locationPos = Integer.parseInt(number);

        Optional<ControlLocation> optionalControlLocation = locationManager.getLocationFromKey(locationPos);

        if (!optionalControlLocation.isPresent()) {
            sender.sendMessage(BukkitLanguage.LOCATION_NOT_FOUND.getValue()
                    .replace("%type%", "")
                    .replace("%num%", number));
            return;
        }

        boolean hacker = args[1].equalsIgnoreCase("hacker");
        ControlLocation controlLocation = optionalControlLocation.get();
        Optional<Location> optionalLocation = (hacker) ? controlLocation.getHackerLocation() : controlLocation.getStafferLocation();

        if (!optionalLocation.isPresent()) {
            sender.sendMessage(BukkitLanguage.LOCATION_NOT_SET.getValue()
                    .replace("%num%", number)
                    .replace("%type%", args[1].toLowerCase()));
            return;
        }

        Player player = Bukkit.getPlayer(sender.getName());
        player.teleport(optionalLocation.get());

        sender.sendMessage(BukkitLanguage.LOCATION_TELEPORTED.getValue()
                .replace("%num%", number)
                .replace("%type%", args[1].toLowerCase()));
    }

    @Override
    public List<CommandArgument> getArguments() {
        List<CommandArgument> arguments = new ArrayList<>();

        List<String> args = new ArrayList<>();
        args.add("hacker");
        args.add("staffer");

        arguments.add(new LiteralCommandArgument(true, args, (sender, arg) -> commandManager.sendHelpMenu(sender)));
        arguments.add(new PositiveIntegerCommandArgument(false, (sender, arg) -> {
            String message = BukkitLanguage.NOT_A_NUMBER.getValue()
                    .replace("%string%", arg);

            sender.sendMessage(message);
        }));

        return arguments;
    }

    @Override
    public List<String> handleTabComplete(ControlXSender sender, String[] args) {
        if (args.length == 2) {
            return Stream.of("hacker", "staffer")
                    .filter(suggestion -> suggestion.toLowerCase().startsWith(args[1].toLowerCase()))
                    .collect(Collectors.toList());
        }

        if (args.length == 3) {
            List<Integer> suggestions = locationManager.getLocationKeys();

            return suggestions
                    .stream()
                    .map(String::valueOf)
                    .filter(suggestion -> suggestion.toLowerCase().startsWith(args[2].toLowerCase()))
                    .collect(Collectors.toList());
        }

        return super.handleTabComplete(sender, args);
    }

}
