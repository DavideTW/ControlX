package me.davidetw.controlx.common.platform.proxy.commands.impl;

import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.abstraction.ControlXCommand;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;

public final class FinishCommand extends AbstractControlXCommand {

    public FinishCommand() {
        super("finish", "bcontrolx.finish", "", null, false); // TODO:
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        String playerName = args[0];


    }

    @Override
    public List<ControlXCommand> getSubCommands() {
        return List.of();
    }
}
