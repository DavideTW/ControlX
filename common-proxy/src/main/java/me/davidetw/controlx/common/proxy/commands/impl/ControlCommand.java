package me.davidetw.controlx.common.proxy.commands.impl;

import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.arguments.impl.OnlinePlayerCommandArgument;
import me.davidetw.controlx.common.config.abstraction.model.FastCommand;
import me.davidetw.controlx.common.control.ControlManager;
import me.davidetw.controlx.common.control.model.CurrentControl;
import me.davidetw.controlx.common.plugin.ControlXPlugin;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.proxy.permission.ControlXProxyPermission;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.proxy.plugin.bootstrap.ProxyControlXBootstrap;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public final class ControlCommand extends AbstractControlXCommand {

    private final ControlXPlugin plugin;
    private final ProxyControlXBootstrap boostrap;
    private final ControlXSenderFactory<?> senderFactory;
    private final ControlManager controlManager;

    public ControlCommand(ProxyControlXPlugin plugin) {
        super(
                "Control",
                ControlXProxyPermission.COMMAND_CONTROL,
                "<playerName>",
                "Control a player",
                true,
                ProxyConfig.CONTROL_ALIASES.getValue()
        );

        this.plugin = plugin;
        this.boostrap = plugin.getBoostrap();
        this.senderFactory = plugin.getSenderFactory();
        this.controlManager = plugin.getControlManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        String stafferName = sender.getName();

        String hackerName = args[0];
        if (hackerName.equalsIgnoreCase(stafferName)) {
            sender.sendMessage(ProxyLanguage.CANNOT_CONTROL_YOURSELF.getValue());
            return;
        }

        Optional<ControlXSender> hackerOptional = senderFactory.wrap(hackerName);
        if (hackerOptional.isEmpty()) return;

        ControlXSender hacker = hackerOptional.get();
        hackerName = hacker.getName();

        if (hacker.hasPermission(ControlXProxyPermission.CONTROL_EXEMPT)) {
            sender.sendMessage(ProxyLanguage.PLAYER_EXEMPT.getValue()
                    .replace("%hacker%", hackerName));
            return;
        }

        if (controlManager.isUnderControl(hackerName)) {
            sender.sendMessage(ProxyLanguage.PLAYER_ALREADY_UNDER_CONTROL.getValue()
                    .replace("%hacker%", hackerName));
            return;
        }

        Optional<CurrentControl> stafferControl = controlManager.getControlFromStaffer(stafferName);

        if (stafferControl.isPresent()) {
            CurrentControl control = stafferControl.get();

            sender.sendMessage(ProxyLanguage.ONLY_ONE_CONTROL.getValue()
                    .replace("hacker%", control.getPlayerInfo().getPlayerName()));
            return;
        }

        String controlServerName = ProxyConfig.CONTROL_SERVER.getValue();

        if (controlServerName.equals("DEFAULT")) {
            sender.sendMessage(ProxyLanguage.SERVER_NOT_SET.getValue());
            return;
        }

        String finalHackerName = hackerName;
        boostrap.isServerOnline(controlServerName).thenAccept(status -> {
            if (!status) {
                sender.sendMessage(ProxyLanguage.SERVER_OFFLINE.getValue());
                return;
            }

            controlManager.addCurrentControl(stafferName, finalHackerName);
            boostrap.sendPlayerToServer(stafferName, controlServerName);
            boostrap.sendPlayerToServer(finalHackerName, controlServerName);

            sendFastCommands(sender, finalHackerName);

            if (ProxyConfig.TITLE_ENABLED.getValue()) {
                plugin.getScheduler().later(
                        () ->
                                boostrap.sendTitle(
                                        finalHackerName,
                                        ProxyConfig.TITLE_TEXT.getValue(),
                                        ProxyConfig.SUBTITLE_TEXT.getValue(),
                                        ProxyConfig.STAY_SECONDS.getValue(),
                                        ProxyConfig.FADEIN_SECONDS.getValue(),
                                        ProxyConfig.FADEOUT_SECONDS.getValue()
                                ),
                        1,
                        TimeUnit.SECONDS
                );
            }

            String message = ProxyLanguage.CONTROL_BROADCAST.getValue()
                    .replace("%hacker%", finalHackerName)
                    .replace("%staff%", stafferName);

            plugin.getOnlineSenders().stream()
                    .filter(onlineSender -> onlineSender.hasPermission(ControlXProxyPermission.CONTROL_NOTIFY))
                    .forEach(onlineSender -> onlineSender.sendMessage(message));

            plugin.getScheduler().later(() -> boostrap.sendPluginMessage("controlx:control", sender.getName() + ":" + hacker.getName(), controlServerName), 1, TimeUnit.SECONDS);
        });
    }

    public void sendFastCommands(ControlXSender staffer, String hackerName) {
        staffer.sendMessage(ProxyLanguage.CONTROL_INFO_MESSAGE.getValue()
                .replace("%hacker%", hackerName));

        TextComponent finalText = Component.text("");
        for (FastCommand specialMessage : ProxyLanguage.CONTROL_FAST_COMMANDS.getValue()) {
            TextComponent message = Component.text(specialMessage.getText());

            message = message.hoverEvent(HoverEvent.hoverEvent(HoverEvent.Action.SHOW_TEXT, Component.text(specialMessage.getHoverMessage())));
            message = message.clickEvent(ClickEvent.clickEvent(specialMessage.getClickAction(), specialMessage.getClickMessage()
                    .replace("%hacker%", hackerName)));

            finalText = finalText.append(message);
            finalText = finalText.append(Component.text(" "));
        }

        staffer.sendMessage(finalText);
    }

    @Override
    public List<CommandArgument> getArguments() {
        return List.of(
                new OnlinePlayerCommandArgument(
                        plugin.getBoostrap(),
                        true,
                        (sender, arg) -> sender.sendMessage(ProxyLanguage.PLAYER_NOT_ONLINE.getValue()
                                .replace("%hacker%", arg))
                )
        );
    }

    @Override
    public List<String> handleTabComplete(ControlXSender sender, String[] args) {
        if (args.length == 0 || args.length == 1) {
            String prefix = args.length == 0 ? "" : args[0];

            return plugin.getOnlineSenders().stream()
                    .filter(onlineSender -> !onlineSender.getName().equals(sender.getName()))
                    .filter(onlineSender -> !controlManager.isUnderControl(onlineSender.getName()))
                    .filter(onlineSender -> !onlineSender.hasPermission(ControlXProxyPermission.CONTROL_EXEMPT))
                    .map(ControlXSender::getName)
                    .filter(name -> name.toLowerCase().startsWith(prefix.toLowerCase()))
                    .collect(Collectors.toList());
        }

        return super.handleTabComplete(sender, args);
    }

}
