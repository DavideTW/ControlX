package me.davidetw.controlx.spigot.command;

import me.davidetw.controlx.common.commands.manager.CommandManager;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import me.davidetw.controlx.spigot.ControlXSpigotPlugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;

import java.util.List;

public final class ControlXSpigotCommand implements TabExecutor {

    private final CommandManager<?> commandManager;
    private final ControlXSenderFactory<CommandSender> senderFactory;

    public ControlXSpigotCommand(ControlXSpigotPlugin plugin) {
        this.commandManager = plugin.getCommandManager();
        this.senderFactory = plugin.getSenderFactory();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        commandManager.handleCommand(command.getName(), senderFactory.getSender(sender), args);
        return true;
    }


    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        return commandManager.handleTabComplete(command.getName(), senderFactory.getSender(sender), args);
    }

}
