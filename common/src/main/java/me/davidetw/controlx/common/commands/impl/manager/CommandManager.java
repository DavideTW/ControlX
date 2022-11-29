package me.davidetw.controlx.common.commands.impl.manager;

import me.davidetw.controlx.common.commands.generic.ControlXCommand;
import me.davidetw.controlx.common.commands.impl.FinishCommand;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CommandManager {

    private final Map<String, ControlXCommand> commands;

    public CommandManager() {
        commands = new HashMap<>();
        commands.put("finish", new FinishCommand());
    }

    public void handleCommand(String commandName, ControlXSender sender, String[] args){
        ControlXCommand controlXCommand = commands.get(commandName);

        // Check perms
        if (controlXCommand.hasPermission()){
            if (!sender.hasPermission(controlXCommand.getPermission().get())){
                sender.sendMessage(NO_PERMISSION);
                return;
            }
        }
        // Check sender
        // Check args

        controlXCommand.onCommand(sender, args);
    }
}
