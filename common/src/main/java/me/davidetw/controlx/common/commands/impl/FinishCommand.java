package me.davidetw.controlx.common.commands.impl;

import me.davidetw.controlx.common.commands.generic.AbstractControlXCommand;

public class FinishCommand extends AbstractControlXCommand {

    public FinishCommand() {
        super("finish", "bcontrolx.finish", "", null);
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {


    }
}
