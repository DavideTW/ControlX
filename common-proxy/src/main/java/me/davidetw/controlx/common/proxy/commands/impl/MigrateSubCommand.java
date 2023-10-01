package me.davidetw.controlx.common.proxy.commands.impl;

import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.arguments.impl.LiteralCommandArgument;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.proxy.control.ProxyControlManager;
import me.davidetw.controlx.common.proxy.permission.ControlXProxyPermission;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class MigrateSubCommand extends AbstractControlXCommand {

    private final ProxyControlManager controlManager;

    public MigrateSubCommand(ProxyControlXPlugin plugin) {
        super(
                "migrate",
                ControlXProxyPermission.COMMAND_MIGRATE,
                "<file | mysql>",
                "Migrate old data from file or mysql to new database",
                false
        );

        this.controlManager = plugin.getControlManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {

    }

    @Override
    public List<CommandArgument> getArguments() {
        return List.of(
                new LiteralCommandArgument(
                        true,
                        List.of("file", "mysql"),
                        (errorSender, arg) -> errorSender.sendMessage(ProxyLanguage.PLAYER_NOT_FOUND.getValue().replace("%name%", arg)) // TODO:
                )
        );
    }

    @Override
    public List<String> handleTabComplete(ControlXSender sender, String[] args) {
        if (args.length == 2) {
            return Stream.of("file", "mysql")
                    .filter(suggestion -> suggestion.toLowerCase().startsWith(args[1].toLowerCase()))
                    .collect(Collectors.toList());
        }

        return super.handleTabComplete(sender, args);
    }

}
