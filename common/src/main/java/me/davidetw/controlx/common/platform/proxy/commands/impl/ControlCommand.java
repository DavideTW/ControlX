package me.davidetw.controlx.common.platform.proxy.commands.impl;

import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.abstraction.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.impl.arguments.OnlinePlayerCommandArgument;
import me.davidetw.controlx.common.platform.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.platform.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.plugin.ControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;

public final class ControlCommand extends AbstractControlXCommand {

    private final ControlXPlugin plugin;
    private final ControlXBoostrap boostrap;

    public ControlCommand(ProxyControlXPlugin plugin) {
        super("Controlx", "bcontrolx.control", "<playerName>", "Control a player", true);
        this.plugin = plugin;
        this.boostrap = plugin.getBoostrap();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        if (ProxyConfig.CONTROL_SERVER.getValue().equals("DEFAULT")) {
            sender.sendMessage(ProxyLanguage.SERVER_NOT_SET.getValue());
            return;
        }

        boostrap.isServerOnline("");
    }

    @Override
    public List<CommandArgument> getCommandArguments() {
        return List.of(
                new OnlinePlayerCommandArgument(plugin.getBoostrap(), true, ProxyLanguage.PLAYER_NOT_ONLINE.getValue())
        );
    }

}
