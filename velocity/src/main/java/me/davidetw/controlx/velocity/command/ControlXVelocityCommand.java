package me.davidetw.controlx.velocity.command;

import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.command.SimpleCommand;
import me.davidetw.controlx.common.commands.manager.CommandManager;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import me.davidetw.controlx.velocity.ControlXVelocityPlugin;

import java.util.List;

public final class ControlXVelocityCommand implements SimpleCommand {

    private final CommandManager<?> commandManager;
    private final ControlXSenderFactory<CommandSource> factory;
    private final String command;

    public ControlXVelocityCommand(ControlXVelocityPlugin plugin, String command) {
        this.factory = plugin.getSenderFactory();
        this.commandManager = plugin.getCommandManager();
        this.command = command;
    }

    @Override
    public void execute(Invocation invocation) {
        commandManager.handleCommand(command, factory.getSender(invocation.source()), invocation.arguments());
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        return commandManager.handleTabComplete(command, factory.getSender(invocation.source()), invocation.arguments());
    }

}
