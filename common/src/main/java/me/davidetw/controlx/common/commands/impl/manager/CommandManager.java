package me.davidetw.controlx.common.commands.impl.manager;

import me.davidetw.controlx.common.commands.abstraction.ControlXCommand;
import me.davidetw.controlx.common.commands.abstraction.arguments.CommandArgument;
import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class CommandManager {

    private final List<ControlXCommand> commands;

    public CommandManager() {
        commands = new ArrayList<>();
        loadCommands();
    }

    protected final void addCommands(ControlXCommand... commandsToAdd) {
        commands.addAll(List.of(commandsToAdd));
    }

    public abstract void loadCommands(); // TODO: Siamo sicuri di ridefinire il metodo loadCommands? Magari rivedere meglio con metodo addCommands e costruttore

    public final void handleCommand(String commandName, ControlXSender sender, String[] args) {
        ControlXCommand command = commands
                .stream()
                .filter(cmd -> cmd.getName().equals(commandName))
                .findFirst()
                .orElse(null);

        handleCommand(command, sender, args, 0);
    }

    private void handleCommand(ControlXCommand command, ControlXSender sender, String[] args, int subCommandIndex) {
        if (command == null) {
            // TODO: Aggiungere clickevent su link discord
            // TODO: Aggiungere informazioni errore? -> Metodo nel boostrap per segnalare sti errori, con codice, link discord  ecc
            sender.sendMessage("Internal error while finding this command. Contact the support (discord.tw-project.it).");
            return;
        }

        List<CommandArgument> arguments = command.getCommandArguments();
        int requiredArgumentsSize = (int) arguments.stream()
                .filter(CommandArgument::isRequired)
                .count();

        // TODO: Se verranno aggiunti comandi in cui c'è un subCommand dopo un argument questo if andrà rifatto.
        // TODO: testare if
        if (args.length <= command.getSubCommands().size() + requiredArgumentsSize) {
            Optional<String> permissionOptional = command.getPermission();

            if (permissionOptional.isPresent() && !sender.hasPermission(permissionOptional.get())) {
                sender.sendMessage(ProxyLanguage.NO_PERMISSION.getValue());
                return;
            }

            if (command.isOnlyPlayer() && sender.isConsole()) {
                sender.sendMessage(ProxyLanguage.ONLY_PLAYER.getValue());
                return;
            }

            if (!arguments.isEmpty()){
                for(int i = 0; i < arguments.size(); i++){
                    CommandArgument arg = arguments.get(i);
                    if (!arg.isRequired()) continue;

                    if (arg.validate(args[subCommandIndex + i])) continue; // TODO: Testare

                    sender.sendMessage(arg.getErrorMessage()); // TODO: replace placeholder
                    return;
                }
            }

            command.onCommand(sender, args);
            return;
        }

        String subCommandName = args[subCommandIndex];

        command.getSubCommands()
                .stream()
                .filter(cmd -> cmd.getName().equals(subCommandName))
                .findFirst()
                .ifPresentOrElse(
                        cmd -> handleCommand(cmd, sender, args, subCommandIndex + 1),
                        () -> sendHelpMenu(sender)
                );
    }

    private void sendHelpMenu(ControlXSender sender) {
        // TODO: Sendare help
    }
}
