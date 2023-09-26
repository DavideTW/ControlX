package me.davidetw.controlx.bungee.command;

import me.davidetw.controlx.bungee.ControlXBungeePlugin;
import me.davidetw.controlx.common.commands.manager.CommandManager;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.event.TabCompleteEvent;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.TabExecutor;

import java.util.List;

public final class ControlXBungeeCommand extends Command implements TabExecutor {

    private final CommandManager<?> commandManager;
    private final ControlXSenderFactory<CommandSender> factory;
    private final String command;

    public ControlXBungeeCommand(ControlXBungeePlugin plugin, String command, List<String> aliases) {
        super(command, "", aliases.toArray(new String[0]));
        this.factory = plugin.getSenderFactory();
        this.commandManager = plugin.getCommandManager();
        this.command = command;
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        commandManager.handleCommand(command, factory.getSender(sender), args);
    }

    @Override
    public Iterable<String> onTabComplete(CommandSender sender, String[] args) {
        return commandManager.handleTabComplete(command, factory.getSender(sender), args);
    }

}
