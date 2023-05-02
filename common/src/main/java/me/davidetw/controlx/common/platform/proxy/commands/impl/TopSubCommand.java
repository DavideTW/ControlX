package me.davidetw.controlx.common.platform.proxy.commands.impl;

import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.platform.proxy.control.ProxyControlManager;
import me.davidetw.controlx.common.platform.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.sender.ControlXSender;

public class TopSubCommand extends AbstractControlXCommand {

    private ProxyControlManager controlManager;

    public TopSubCommand(ProxyControlXPlugin plugin) {
        super("top", "top","", "Show the top staffers of controls", false);
        this.controlManager = plugin.getControlManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {

    }

}
