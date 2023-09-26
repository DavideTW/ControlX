package me.davidetw.controlx.common.proxy.commands.impl;

import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.arguments.impl.LiteralCommandArgument;
import me.davidetw.controlx.common.control.ControlManager;
import me.davidetw.controlx.common.control.model.ControlXPlayerInfo;
import me.davidetw.controlx.common.control.model.CurrentControl;
import me.davidetw.controlx.common.plugin.ControlXPlugin;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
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
    private final ControlManager controlManager;

    public FinishCommand(ProxyControlXPlugin plugin) {
        super("Finish",
                "finish",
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

        int id = controlManager.finishCurrentControl(control);

        Component finalFinishMessage = sendNotify(sender, hackerName, id);
        plugin.getOnlineSenders().stream()
                .filter(onlineSender -> onlineSender.hasPermission("bcontrolx.finish.notify"))
                .forEach(onlineSender -> onlineSender.sendMessage(finalFinishMessage));
    }

    private Component sendNotify(ControlXSender sender, String hackerName, int id) {
        Component finishMessage = Component.text(
                ProxyLanguage.FINISH_STAFFERS.getValue()
                        .replace("%hacker%", hackerName)
                        .replace("%staff%", sender.getName())
        );

        if (id != -1) {
            finishMessage = finishMessage
                    .clickEvent(ClickEvent.clickEvent(ClickEvent.Action.RUN_COMMAND, "/BControlX playerinfo " + hackerName + " " + id))
                    .hoverEvent(Component.text("§eClick to view information about the control."));
        }

        // TODO: Testare il click

        return finishMessage;
    }

    private void sendPlayerInfoToServer(ControlXPlayerInfo playerInfo) {
        String playerName = playerInfo.getPlayerName();
        String playerServer = playerInfo.getPlayerServer();

        String currentPlayerServer = boostrap.getPlayerServerName(playerName);

        if (!playerServer.equals(currentPlayerServer)) {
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

    // TODO: Vedere se riuscire ad usare lo stesso codice sia per arguments sia per tabcomplete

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
