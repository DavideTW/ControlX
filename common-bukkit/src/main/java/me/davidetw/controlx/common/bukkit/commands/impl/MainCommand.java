package me.davidetw.controlx.common.bukkit.commands.impl;

import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.abstraction.ControlXCommand;
import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;

public final class MainCommand extends AbstractControlXCommand {

    private final CommandManager commandManager;

    public MainCommand(BukkitControlXPlugin plugin) {
        super("controlx", "controlx.help", "", "Show this menu", false);

        this.commandManager = plugin.getCommandManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        commandManager.sendHelpMenu(sender);
    }

    @Override
    public List<ControlXCommand> getSubCommands() {
        return List.of(
                new ReloadSubCommand()
        );
    }

}
