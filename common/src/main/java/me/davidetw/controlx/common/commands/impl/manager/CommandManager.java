package me.davidetw.controlx.common.commands.impl.manager;

import me.davidetw.controlx.common.commands.abstraction.ControlXCommand;
import me.davidetw.controlx.common.commands.abstraction.arguments.CommandArgument;
import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.plugin.AbstractControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.sender.ControlXSender;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent.Action;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
            sender.sendMessage("§cInternal error while finding this command. Contact the support (discord.tw-project.it).");
            return;
        }

        List<CommandArgument> arguments = command.getCommandArguments();
        int requiredArgumentsSize = (int) arguments.stream()
                .filter(CommandArgument::isRequired)
                .count();

        // TODO: Se verranno aggiunti comandi in cui c'è un subCommand dopo un argument questo if andrà rifatto.

        if (!command.hasSubCommands() || args.length >= requiredArgumentsSize) {
            Optional<String> permissionOptional = command.getPermission();

            if (permissionOptional.isPresent() && !sender.hasPermission(permissionOptional.get())) {
                sender.sendMessage(ProxyLanguage.NO_PERMISSION.getValue());
                return;
            }

            if (command.isOnlyPlayer() && sender.isConsole()) {
                sender.sendMessage(ProxyLanguage.ONLY_PLAYER.getValue());
                return;
            }

            if (!arguments.isEmpty()) {
                for (int i = 0; i < arguments.size(); i++) {
                    CommandArgument arg = arguments.get(i);
                    if (!arg.isRequired()) continue; // TODO: E se non è richiesto ma è specificato? fare check

                    String currentArg = args[subCommandIndex + i];

                    if (arg.validate(currentArg)) continue;

                    sender.sendMessage(arg.getErrorMessage()
                            .replace("%name%", currentArg)
                    );
                    return;
                }
            }

            command.onCommand(sender, args);
            return;
        }

        String subCommandName = (args.length <= subCommandIndex) ? "" : args[subCommandIndex];

        command.getSubCommands()
                .stream()
                .filter(cmd -> cmd.getName().equals(subCommandName))
                .findFirst()
                .ifPresentOrElse(
                        cmd -> handleCommand(cmd, sender, args, subCommandIndex + 1),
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
        Optional<String> permission = command.getPermission();

        String currentUsage = (previousHelp.isEmpty()) ? "/" + command.getUsage() : previousHelp + " " + command.getUsage();

        if (permission.isEmpty() || sender.hasPermission(permission.get())) {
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

        command.getSubCommands().forEach(subCommand -> sendCommandHelp(sender, subCommand, currentUsage));
    }

}
