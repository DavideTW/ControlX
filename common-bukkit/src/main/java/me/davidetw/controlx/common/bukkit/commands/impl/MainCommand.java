package me.davidetw.controlx.common.bukkit.commands.impl;

import me.davidetw.controlx.common.bukkit.permission.ControlXBukkitPermission;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.commands.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.ControlXCommand;
import me.davidetw.controlx.common.commands.manager.CommandManager;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;

public final class MainCommand extends AbstractControlXCommand {

    private final BukkitControlXPlugin plugin;
    private final CommandManager<?> commandManager;

    public MainCommand(BukkitControlXPlugin plugin) {
        super(
                "ControlX",
                ControlXBukkitPermission.COMMAND_HELP,
                "",
                "Show this menu",
                false
        );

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
                new SetSubCommand(plugin),
                new TeleportSubCommand(plugin),
                new ListSubCommand(plugin),
                new RemoveSubCommand(plugin)
        );
    }

}
