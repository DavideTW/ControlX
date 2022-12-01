package me.davidetw.controlx.common.platform.proxy.commands;

import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.sender.ControlXSender;

public final class FinishCommand extends AbstractControlXCommand {

    public FinishCommand() {
        super("bcontrolx.finish", "", null, false); // TODO:
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        String playerName = args[0];
    }
}
