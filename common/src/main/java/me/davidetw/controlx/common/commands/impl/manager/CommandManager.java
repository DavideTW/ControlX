package me.davidetw.controlx.common.commands.impl.manager;

import me.davidetw.controlx.common.commands.abstraction.ControlXCommand;
import me.davidetw.controlx.common.platform.proxy.commands.FinishCommand;
import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class CommandManager {

    private final Map<String, ControlXCommand> commands;

    public CommandManager() {
        commands = new HashMap<>();
        commands.put("finish", new FinishCommand());
    }

    public void handleCommand(String commandName, ControlXSender sender, String[] args){
        ControlXCommand command = commands.get(commandName);

        if (command == null){
            // TODO: Aggiungere clickevent su link discord
            // TODO: Aggiungere informazioni errore? -> Metodo nel boostrap per segnalare sti errori, con codice, link discord  ecc
            sender.sendMessage("Internal error while finding this command. Contact the support (discord.tw-project.it).");
            return;
        }

        Optional<String> permissionOptional = command.getPermission();

        // Check perms
        if (permissionOptional.isPresent() && !sender.hasPermission(permissionOptional.get())){
            sender.sendMessage(ProxyLanguage.NO_PERMISSION.getValue());
            return;
        }

        // Check sender
        if (command.isOnlyPlayer() && sender.isConsole()){
            sender.sendMessage(ProxyLanguage.ONLY_PLAYER.getValue());
            return;
        }

        // Check arguments

        command.onCommand(sender, args);
    }
}
