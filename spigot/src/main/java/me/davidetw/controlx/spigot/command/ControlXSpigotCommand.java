package me.davidetw.controlx.spigot.command;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import me.davidetw.controlx.spigot.ControlXSpigotPlugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public final class ControlXSpigotCommand implements CommandExecutor {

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

}
