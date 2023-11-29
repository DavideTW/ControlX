package me.davidetw.controlx.common.proxy.commands.impl;

import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.arguments.impl.LiteralCommandArgument;
import me.davidetw.controlx.common.control.model.ControlXPlayerInfo;
import me.davidetw.controlx.common.control.model.CurrentControl;
import me.davidetw.controlx.common.plugin.ControlXPlugin;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.proxy.control.ProxyControlManager;
import me.davidetw.controlx.common.proxy.permission.ControlXProxyPermission;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.proxy.plugin.bootstrap.ProxyControlXBootstrap;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public final class FinishCommand extends AbstractControlXCommand {

    private final ControlXPlugin plugin;
    private final ProxyControlXBootstrap boostrap;
    private final ControlXSenderFactory<?> senderFactory;
    private final ProxyControlManager controlManager;

    public FinishCommand(ProxyControlXPlugin plugin) {
        super(
                "Finish",
                ControlXProxyPermission.COMMAND_FINISH,
                "<playerName>",
                "End to control a player",
                true
        );
        this.plugin = plugin;
        this.senderFactory = plugin.getSenderFactory();
        this.boostrap = plugin.getBoostrap();
        this.controlManager = plugin.getControlManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        String hackerName = args[0];

        Optional<CurrentControl> controlFromPlayer = controlManager.getControlFromPlayer(hackerName);
        if (controlFromPlayer.isEmpty()) return;

        CurrentControl control = controlFromPlayer.get();
        // hackerName = control.getPlayerInfo().getPlayerName();

        if (ProxyConfig.RETURN_HACKER.getValue()) {
            sendPlayerInfoToServer(control.getPlayerInfo());
        }

        if (ProxyConfig.RETURN_STAFFER.getValue()) {
            sendPlayerInfoToServer(control.getStafferInfo());
        }

        boostrap.sendPluginMessage("controlx:finish", sender.getName() + ":" + hackerName, ProxyConfig.CONTROL_SERVER.getValue());

        Optional<ControlXSender> optionalHacker = senderFactory.wrap(hackerName);
        if (optionalHacker.isEmpty()) return; // Required by the argument

        optionalHacker.get().sendMessage(ProxyLanguage.FINISH_HACKER.getValue());

        controlManager.finishCurrentControl(control).thenAccept(id -> {
            Component finalFinishMessage = sendNotify(sender, hackerName, id);
            plugin.getOnlineSenders().stream()
                    .filter(onlineSender -> onlineSender.hasPermission(ControlXProxyPermission.FINISH_NOTIFY))
                    .forEach(onlineSender -> onlineSender.sendMessage(finalFinishMessage));
        } );
    }

    private Component sendNotify(ControlXSender sender, String hackerName, int id) {
        Component finishMessage = Component.text(
                ProxyLanguage.FINISH_STAFFERS.getValue()
                        .replace("%hacker%", hackerName)
                        .replace("%staff%", sender.getName())
        );

        if (id != -1) {
            int lastIndex = controlManager.getPlayerControls(hackerName).size();
            finishMessage = finishMessage
                    .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND, "/BControlX playerinfo " + hackerName + " " + lastIndex))
                    .hoverEvent(Component.text("§eClick to view information about the control."));
        }

        return finishMessage;
    }

    private void sendPlayerInfoToServer(ControlXPlayerInfo playerInfo) {
        String playerName = playerInfo.getPlayerName();
        String playerServer = playerInfo.getPlayerServer();

        Optional<String> optionalServer = boostrap.getPlayerServerName(playerName);
        if (optionalServer.isEmpty()) return;

        if (!playerServer.equals(optionalServer.get())) {
            boostrap.sendPlayerToServer(playerName, playerServer);
        }
    }

    @Override
    public List<CommandArgument> getArguments() {
        return List.of(
                new LiteralCommandArgument(
                        true,
                        controlManager.getCurrentControls()
                                .stream()
                                .map(control -> control.getPlayerInfo().getPlayerName())
                                .collect(Collectors.toList()),
                        (sender, arg) -> sender.sendMessage(ProxyLanguage.PLAYER_NOT_IN_CONTROL.getValue().replace("%hacker%", arg))
                )
        );
    }

    // TODO: Update: Vedere se riuscire ad usare lo stesso codice sia per arguments sia per tabcomplete

    @Override
    public List<String> handleTabComplete(ControlXSender sender, String[] args) {
        if (args.length == 0 || args.length == 1) {
            String prefix = args.length == 0 ? "" : args[0];

            return controlManager.getCurrentControls()
                    .stream()
                    .map(control -> control.getPlayerInfo().getPlayerName())
                    .filter(name -> name.toLowerCase().startsWith(prefix.toLowerCase()))
                    .collect(Collectors.toList());
        }

        return super.handleTabComplete(sender, args);
    }

}
