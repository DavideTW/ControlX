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
import me.davidetw.controlx.common.plugin.ControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class FinishCommand extends AbstractControlXCommand {

    private final ControlXPlugin plugin;
    private final ControlXSenderFactory<?> senderFactory;
    private final ControlXBoostrap boostrap;
    private final ControlManager controlManager;

    public FinishCommand(ProxyControlXPlugin plugin) {
        super("Finish", "bcontrolx.finish", "<playerName>", "End to control a player", true);
        this.plugin = plugin;
        this.senderFactory = plugin.getSenderFactory();
        this.boostrap = plugin.getBoostrap();
        this.controlManager = plugin.getControlManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        String playerName = args[0];


        Component finalFinishMessage = finishMessage;
        plugin.getOnlineSenders().stream()
                .filter(onlineSender -> onlineSender.hasPermission("bcontrolx.finish.notify"))
                .forEach(onlineSender -> onlineSender.sendMessage(finalFinishMessage));
    }

    private void sendPlayerInfo(ControlXPlayerInfo playerInfo) {
        String playerName = playerInfo.getPlayerName();
        String playerServer = playerInfo.getPlayerServer();

        String currentPlayerServer = boostrap.getPlayerServerName(playerName);

        if (!playerServer.equals(currentPlayerServer)) {
            boostrap.sendPlayerToServer(playerName, playerServer);
        }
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
