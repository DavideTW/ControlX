package me.davidetw.controlx.velocity.command;

import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.command.SimpleCommand;
import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import me.davidetw.controlx.velocity.ControlXVelocityPlugin;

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
        ControlXSender sender = factory.getSender(invocation.source());
        commandManager.handleCommand(command, sender, invocation.arguments());
    }

}
