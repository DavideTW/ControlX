package me.davidetw.controlx.common.platform.proxy.commands.impl;

import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.abstraction.ControlXCommand;
import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.platform.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;

public final class MainCommand extends AbstractControlXCommand {

    private final ProxyControlXPlugin plugin;
    private final CommandManager<?> commandManager;

    public MainCommand(ProxyControlXPlugin plugin) {
        super("BControlX", "", "Show this menu", false);

        this.plugin = plugin;
        this.commandManager = plugin.getCommandManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        commandManager.sendHelpMenu(sender);
    }

    @Override
    public List<ControlXCommand> getSubCommands() {
        return List.of(
                new ReloadSubCommand(),
                new ListSubCommand(plugin),
                new TopSubCommand(plugin),
                new StaffInfoCommand(plugin)
        );
    }

}
