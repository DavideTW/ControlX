package me.davidetw.controlx.common.commands.impl.manager;

import me.davidetw.controlx.common.commands.generic.ControlXCommand;
import me.davidetw.controlx.common.commands.impl.FinishCommand;

import java.util.ArrayList;
import java.util.List;

public class CommandManager {

    private final List<ControlXCommand> commands;

    public CommandManager() {
        commands = new ArrayList<>();
        commands.add(new FinishCommand());
    }

}
