package me.davidetw.controlx.common.proxy.commands.impl;

import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.arguments.impl.LiteralCommandArgument;
import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.formatter.ControlXDateFormatter;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.proxy.control.ProxyControlManager;
import me.davidetw.controlx.common.proxy.control.model.SavedControl;
import me.davidetw.controlx.common.proxy.permission.ControlXProxyPermission;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class InfoSubCommand extends AbstractControlXCommand {

    private final ProxyControlManager controlManager;

    private final boolean isStaffer;

    public InfoSubCommand(ProxyControlXPlugin plugin, String commandName) {
        super(
                commandName,
                commandName.equals("staffinfo") ?
                        ControlXProxyPermission.COMMAND_INFO_STAFF :
                        ControlXProxyPermission.COMMAND_INFO_PLAYER,
                commandName.equals("staffinfo") ? "<stafferName> <index>" : "<playerName> <index>",
                "Show information about controls of a " + (commandName.equals("staffinfo") ? "staffer" : "player"),
                false
        );
        this.controlManager = plugin.getControlManager();

        isStaffer = commandName.equals("staffinfo");
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        if (args.length == 2) {
            handleControlsCommand(sender, args);
            return;
        }

        handleControlCommand(sender, args);
    }

    private void handleControlsCommand(ControlXSender sender, String[] args) {
        String playerName = args[1];

        List<Integer> controls = isStaffer ?
                controlManager.getStafferControls(playerName) :
                controlManager.getPlayerControls(playerName);

        int firstControlId = controls.get(0);
        int lastControlId = controls.get(controls.size() - 1);

        controlManager.getSavedControl(firstControlId).thenAccept(optionalFirstControl -> {
            if (optionalFirstControl.isEmpty()) return;

            SavedControl firstControl = optionalFirstControl.get();

            controlManager.getSavedControl(lastControlId).thenAccept(optionalLastControl -> {
                if (optionalLastControl.isEmpty()) return;

                SavedControl lastControl = optionalLastControl.get();

                long firstDate = firstControl.getEndDate();
                long lastDate = lastControl.getEndDate();

                String diffFirstDate = ControlXDateFormatter.getDiffDate(firstDate);
                String diffLastDate = ControlXDateFormatter.getDiffDate(lastDate);

                ConfigValue<List<String>> configValue = isStaffer ?
                        ProxyLanguage.INFO_STAFFER_CONTROLS :
                        ProxyLanguage.INFO_PLAYER_CONTROLS;

                configValue.getValue()
                        .forEach(message -> sender.sendMessage(message
                                .replace("%name%", playerName)
                                .replace("%num%", String.valueOf(controls.size()))
                                .replace("%data-first%", ControlXDateFormatter.formatDate(firstDate))
                                .replace("%data-last%", ControlXDateFormatter.formatDate(lastDate))
                                .replace("%diff-date-first%", diffFirstDate)
                                .replace("%diff-date-last%", diffLastDate))
                        );
            });
        });
    }

    private void handleControlCommand(ControlXSender sender, String[] args) {
        String playerName = args[1];
        int controlIndex = Integer.parseInt(args[2]);

        List<Integer> controls = isStaffer ?
                controlManager.getStafferControls(playerName) :
                controlManager.getPlayerControls(playerName);
        int controlId = controls.get(controlIndex - 1);

        controlManager.getSavedControl(controlId).thenAccept(optionalControl -> {
            if (optionalControl.isEmpty()) {
                return;
            }

            SavedControl control = optionalControl.get();

            long startDate = control.getStartDate();
            long endDate = control.getEndDate();

            String diffStartDate = ControlXDateFormatter.getDiffDate(startDate);
            String diffEndDate = ControlXDateFormatter.getDiffDate(endDate);

            ProxyLanguage.INFO_CONTROL.getValue()
                    .forEach(message -> sender.sendMessage(message
                            .replace("%name%", control.getPlayerName())
                            .replace("%num%", String.valueOf(controlId))
                            .replace("%staffer%", control.getStafferName())
                            .replace("%data-start%", ControlXDateFormatter.formatDate(startDate))
                            .replace("%data-end%", ControlXDateFormatter.formatDate(endDate))
                            .replace("%diff-date-first%", diffStartDate)
                            .replace("%diff-date-last%", diffEndDate)));
        });
    }

    @Override
    public List<CommandArgument> getArguments(String[] currentArgs) {
        String playerName = currentArgs.length > 1 ? currentArgs[1] : "";

        List<Integer> controls = isStaffer ?
                controlManager.getStafferControls(playerName) :
                controlManager.getPlayerControls(playerName);

        return List.of(
                new LiteralCommandArgument(
                        true,
                        isStaffer ? controlManager.getStaffers() : controlManager.getPlayers(),
                        (errorSender, arg) -> errorSender.sendMessage(ProxyLanguage.PLAYER_NOT_FOUND.getValue().replace("%name%", arg))
                ),
                new LiteralCommandArgument(
                        false,
                        IntStream
                                .range(1, controls.size() + 1)
                                .boxed()
                                .map(String::valueOf)
                                .collect(Collectors.toList()),
                        (errorSender, arg) -> errorSender.sendMessage(ProxyLanguage.WRONG_INDEX_NUMBER.getValue().replace("%num%", arg))
                )
        );
    }

    @Override
    public List<String> handleTabComplete(ControlXSender sender, String[] args) {
        if (args.length == 2) {
            List<String> suggestions = isStaffer ? controlManager.getStaffers() : controlManager.getPlayers();

            return suggestions
                    .stream()
                    .filter(suggestion -> suggestion.toLowerCase().startsWith(args[1].toLowerCase()))
                    .collect(Collectors.toList());
        }

        if (args.length == 3) {
            String playerName = args[1];
            List<Integer> controls = isStaffer ?
                    controlManager.getStafferControls(playerName) :
                    controlManager.getPlayerControls(playerName);

            return IntStream
                    .range(1, controls.size() + 1)
                    .boxed()
                    .map(String::valueOf)
                    .collect(Collectors.toList());
        }

        return super.handleTabComplete(sender, args);
    }

}
