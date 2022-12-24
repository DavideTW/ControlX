package me.davidetw.controlx.common.platform.proxy.commands.impl;

import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.abstraction.ControlXCommand;
import me.davidetw.controlx.common.commands.abstraction.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.impl.arguments.OnlinePlayerCommandArgument;
import me.davidetw.controlx.common.platform.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.platform.proxy.control.ControlManager;
import me.davidetw.controlx.common.platform.proxy.control.objects.ControlXPlayerInfo;
import me.davidetw.controlx.common.platform.proxy.control.objects.CurrentControl;
import me.davidetw.controlx.common.platform.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.*;

public final class FinishCommand extends AbstractControlXCommand {

    private final ProxyControlXPlugin plugin;
    private final ControlXBoostrap boostrap;
    private final ControlManager controlManager;

    public FinishCommand(ProxyControlXPlugin plugin) {
        super("finish", "bcontrolx.finish", "", false); // TODO:
        this.plugin = plugin;
        this.boostrap = plugin.getBoostrap();
        this.controlManager = plugin.getControlManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        String playerName = args[0];


    }

    private void send(ControlXPlayerInfo playerInfo) {
        String playerName = playerInfo.getPlayerName();
        String playerServer = playerInfo.getPlayerServer();

        Optional<String> currentPlayerServer = boostrap.getPlayerServerName(playerName);

        if (currentPlayerServer.isPresent() && !playerServer.equals(currentPlayerServer.get())) {
            boostrap.sendPlayerToServer(playerName, playerServer);
        }
    }

    @Override
    public Map<String, String> getActions() {
        return new HashMap<>(); // TODO: Actions
    }

    @Override
    public List<ControlXCommand> getSubCommands() {
        return new ArrayList<>();
    }

    @Override
    public List<CommandArgument> getCommandArguments() {
        return List.of(
                new OnlinePlayerCommandArgument(boostrap, true, ProxyLanguage.PLAYER_NOT_ONLINE.getValue())
        );
    }
}
