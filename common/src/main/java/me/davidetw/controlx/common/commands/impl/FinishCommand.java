package me.davidetw.controlx.common.commands.impl;

import me.davidetw.controlx.common.commands.generic.AbstractControlXCommand;

public class FinishCommand extends AbstractControlXCommand {

    public FinishCommand() {
        super("bcontrolx.finish", "", null);
    }

    @Override
    public final void onCommand(ControlXSender sender, String[] args) {
        String playerName = args[0];
        
    }
}
