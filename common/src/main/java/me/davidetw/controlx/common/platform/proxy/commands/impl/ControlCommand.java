package me.davidetw.controlx.common.platform.proxy.commands.impl;

import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.abstraction.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.impl.arguments.OnlinePlayerCommandArgument;
import me.davidetw.controlx.common.config.abstraction.object.FastCommand;
import me.davidetw.controlx.common.platform.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.platform.proxy.control.ControlManager;
import me.davidetw.controlx.common.platform.proxy.control.objects.CurrentControl;
import me.davidetw.controlx.common.platform.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.platform.proxy.plugin.bootstrap.ProxyControlXBootstrap;
import me.davidetw.controlx.common.plugin.ControlXPlugin;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

public final class ControlCommand extends AbstractControlXCommand {

    private final ControlXPlugin plugin;
    private final ProxyControlXBootstrap boostrap;
    private final ControlXSenderFactory<?> senderFactory;
    private final ControlManager controlManager;

    public ControlCommand(ProxyControlXPlugin plugin) {
        super("Control",
                "bcontrolx.control",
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
        if (hackerOptional.isEmpty()) {
            sender.sendMessage(ProxyLanguage.PLAYER_NOT_ONLINE.getValue()
                    .replace("%player%", hackerName));
            return;
        }

        ControlXSender hacker = hackerOptional.get();

        if (hacker.hasPermission("controlx.control.exempt")) { // TODO: Classe con tutti i permssi?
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

        boostrap.isServerOnline(controlServerName).whenComplete((status, error) -> {
            if (error != null || !status) {
                sender.sendMessage(ProxyLanguage.SERVER_OFFLINE.getValue());
                return;
            }

            controlManager.addCurrentControl(stafferName, hackerName);
            boostrap.sendPlayerToServer(stafferName, controlServerName);
            boostrap.sendPlayerToServer(hackerName, controlServerName);

            // sendFastCommands(sender, hackerName);

            if (ProxyConfig.TITLE_ENABLED.getValue()) {
                plugin.getScheduler().laterAsync(
                        () ->
                                boostrap.sendTitle(
                                        hackerName,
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
                    .replace("%hacker%", hackerName)
                    .replace("%staff%", stafferName);

            plugin.getOnlineSenders().stream()
                    .filter(onlineSender -> onlineSender.hasPermission("bcontrolx.control.notify"))
                    .forEach(onlineSender -> onlineSender.sendMessage(message));

            // TODO: Send to Bukkit
            // Utils.sendToBukkit("controlx:control",p.getName() + ":" + hacker.getName(),server);
        });
    }

    @Override
    public List<CommandArgument> getCommandArguments() {
        return List.of(
                new OnlinePlayerCommandArgument(
                        plugin.getBoostrap(),
                        true,
                        (sender, arg) -> sender.sendMessage(ProxyLanguage.PLAYER_NOT_ONLINE.getValue().replace("%name%", arg))
                )
        );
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
            finalText = finalText.append(Component.text("  "));
        }

        staffer.sendMessage(finalText);
    }

}
