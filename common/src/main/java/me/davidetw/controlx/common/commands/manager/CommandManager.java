package me.davidetw.controlx.common.commands.manager;

import me.davidetw.controlx.common.commands.ControlXCommand;
import me.davidetw.controlx.common.commands.arguments.CommandArgument;
import me.davidetw.controlx.common.plugin.AbstractControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.sender.ControlXSender;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent.Action;

import java.util.*;
import java.util.stream.Collectors;

import static net.kyori.adventure.text.Component.text;
import static net.kyori.adventure.text.event.ClickEvent.clickEvent;

public abstract class CommandManager<T extends AbstractControlXPlugin> {

    protected final T plugin;
    private final ControlXBootstrap bootstrap;
    private List<ControlXCommand> commands;

    protected CommandManager(T plugin) {
        this.plugin = plugin;
        this.bootstrap = plugin.getBoostrap();
    }

    public void load() {
        commands = new ArrayList<>(getCommands());
    }

    public abstract List<ControlXCommand> getCommands();

    public final List<String> handleTabComplete(String commandName, ControlXSender sender, String[] args) {
        return handleTabComplete(getCommandByName(commandName), sender, args, 0);
    }

    public final List<String> handleTabComplete(ControlXCommand command, ControlXSender sender, String[] args, int depth) {
        if (command == null) {
            // TODO: Aggiungere clickevent su link discord
            // TODO: Aggiungere informazioni errore? -> Metodo nel boostrap per segnalare sti errori, con codice, link discord  ecc
            sender.sendMessage("§cInternal error while finding this command. Contact the support (discord.tw-project.it).");
            return new ArrayList<>();
        }

        if (!command.hasSubCommands()) {
            return command.handleTabComplete(sender, args);
        }

        String subCommandName = (args.length <= depth) ? "" : args[depth];
        List<String> suggestions = command.getCommands()
                .stream()
                .filter(subCommand -> subCommand.getName().startsWith(subCommandName))
                .filter(subCommand -> subCommand.hasPermission(sender))
                .map(ControlXCommand::getName)
                .collect(Collectors.toList());

        return command.getCommandByName(subCommandName)
                .filter(subCommand -> subCommand.hasPermission(sender))
                .map(subCommand -> handleTabComplete(subCommand, sender, args, depth + 1))
                .orElse(suggestions);
    }

    public final void handleCommand(String commandName, ControlXSender sender, String[] args) {
        handleCommand(getCommandByName(commandName), sender, args, 0);
    }

    private void handleCommand(ControlXCommand command, ControlXSender sender, String[] args, int depth) {
        if (command == null) {
            // TODO: Aggiungere clickevent su link discord
            // TODO: Aggiungere informazioni errore? -> Metodo nel boostrap per segnalare sti errori, con codice, link discord  ecc
            sender.sendMessage("§cInternal error while finding this command. Contact the support (discord.tw-project.it).");
            return;
        }

        List<CommandArgument> arguments = command.getArguments(args);
        int requiredArgumentsSize = (int) arguments.stream()
                .filter(CommandArgument::isRequired)
                .count();

        if (args.length >= requiredArgumentsSize + depth && args.length <= arguments.size() + depth) {
            if (!command.hasPermission(sender)) {
                sender.sendMessage(plugin.getNoPermissionMessage());
                return;
            }

            if (command.isOnlyPlayer() && sender.isConsole()) {
                sender.sendMessage(plugin.getOnlyPlayerMessage());
                return;
            }

            for (int i = 0; i < arguments.size(); i++) {
                CommandArgument arg = arguments.get(i);
                if (depth + i >= args.length) break;

                String currentArg = args[depth + i];
                if (arg.validate(currentArg)) continue;

                arg.onFailure().accept(sender, currentArg);
                return;
            }

            command.onCommand(sender, args);
            return;
        }

        String subCommandName = (args.length <= depth) ? "" : args[depth];

        command.getCommandByName(subCommandName)
                .ifPresentOrElse(
                        cmd -> handleCommand(cmd, sender, args, depth + 1),
                        () -> sendHelpMenu(sender)
                );
    }

    public void sendHelpMenu(ControlXSender sender) {
        sender.sendMessage("");
        sender.sendMessage("  " + plugin.getConfigPrefix() + "  ");
        sender.sendMessage("");

        commands.forEach(command -> sendCommandHelp(sender, command));

        sender.sendMessage("");
        sender.sendMessage("  §aDeveloped by §cDavideTW");
        sender.sendMessage("");
    }

    private void sendCommandHelp(ControlXSender sender, ControlXCommand command) {
        sendCommandHelp(sender, command, "");
    }

    private void sendCommandHelp(ControlXSender sender, ControlXCommand command, String previousHelp) {
        String currentUsage = (previousHelp.isEmpty()) ? "§d/" + command.getUsage() : previousHelp + command.getUsage();

        if (command.hasPermission(sender)) {
            Component helpComponent = Component.text(
                    "  " + currentUsage + " §8- " + command.getDescription()
            );

            if (sender.isConsole())
                sender.sendMessage(helpComponent);
            else
                sender.sendMessage(
                        helpComponent
                                .hoverEvent(text(command.getDescription()))
                                .clickEvent(clickEvent(
                                        command.hasArguments() ? Action.SUGGEST_COMMAND : Action.RUN_COMMAND,
                                        bootstrap.strip(currentUsage)
                                ))
                );
        }

        command.getCommands().forEach(subCommand -> sendCommandHelp(sender, subCommand, currentUsage));
    }

    private ControlXCommand getCommandByName(String commandName) {
        return commands
                .stream()
                .filter(cmd -> cmd.getName().equals(commandName))
                .findFirst()
                .orElse(null);
    }

}
