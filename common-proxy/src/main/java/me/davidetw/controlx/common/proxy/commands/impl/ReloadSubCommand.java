package me.davidetw.controlx.common.proxy.commands.impl;

import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.proxy.permission.ControlXProxyPermission;
import me.davidetw.controlx.common.sender.ControlXSender;

public final class ReloadSubCommand extends AbstractControlXCommand {

    public ReloadSubCommand() {
        super(
                "reload",
                ControlXProxyPermission.COMMAND_RELOAD,
                "",
                "Reload the plugin",
                false);
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        // TODO Reload command
    }

}
