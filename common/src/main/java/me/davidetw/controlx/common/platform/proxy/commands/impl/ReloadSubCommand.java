package me.davidetw.controlx.common.platform.proxy.commands.impl;

import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.sender.ControlXSender;

public final class ReloadSubCommand extends AbstractControlXCommand {

    public ReloadSubCommand() {
        super("reload", "reload", "", "Reload the plugin", false);
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {

    }

}
