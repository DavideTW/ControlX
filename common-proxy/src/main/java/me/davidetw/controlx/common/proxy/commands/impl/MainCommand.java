package me.davidetw.controlx.common.proxy.commands.impl;

import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.ControlXCommand;
import me.davidetw.controlx.common.commands.manager.CommandManager;
import me.davidetw.controlx.common.proxy.permission.ControlXProxyPermission;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;

public final class MainCommand extends AbstractControlXCommand {

    private final ProxyControlXPlugin plugin;
    private final CommandManager<?> commandManager;

    public MainCommand(ProxyControlXPlugin plugin) {
        super(
                "BControlX",
                ControlXProxyPermission.COMMAND_HELP,
                "",
                "Show this menu",
                false)
        ;

        this.plugin = plugin;
        this.commandManager = plugin.getCommandManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        commandManager.sendHelpMenu(sender);
    }

    @Override
    public List<ControlXCommand> getCommands() {
        return List.of(
                new ReloadSubCommand(plugin),
                new ListSubCommand(plugin),
                new TopSubCommand(plugin),
                new InfoSubCommand(plugin, "staffinfo"),
                new InfoSubCommand(plugin, "playerinfo"),
                new MigrateSubCommand(plugin)
        );
    }

}
