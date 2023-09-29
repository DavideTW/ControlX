package me.davidetw.controlx.common.proxy.commands.impl;

import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.control.ControlManager;
import me.davidetw.controlx.common.control.model.CurrentControl;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.proxy.permission.ControlXProxyPermission;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;

public final class ListSubCommand extends AbstractControlXCommand {

    private final ControlManager controlManager;

    public ListSubCommand(ProxyControlXPlugin plugin) {
        super(
                "list",
                ControlXProxyPermission.COMMAND_LIST,
                "",
                "Show the current controls in progress",
                false
        );
        this.controlManager = plugin.getControlManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        List<CurrentControl> currentControls = controlManager.getCurrentControls();

        if (currentControls.isEmpty()) {
            ProxyLanguage.LIST_EMPTY.getValue().forEach(sender::sendMessage);
            return;
        }

        ProxyLanguage.LIST_HEADER.getValue().forEach(message -> sender.sendMessage(message
                .replace("%num%", String.valueOf(currentControls.size())))
        );

        currentControls.forEach(control -> sender.sendMessage(ProxyLanguage.LIST_CONTROL.getValue()
                .replace("%staffer%", control.getStafferInfo().getPlayerName())
                .replace("%hacker%", control.getPlayerInfo().getPlayerName()))
        );

        ProxyLanguage.LIST_FOOTER.getValue().forEach(sender::sendMessage);
    }

}
