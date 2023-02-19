package me.davidetw.controlx.velocity.factory;

import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.ConsoleCommandSource;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import me.davidetw.controlx.velocity.ControlXVelocityPlugin;
import net.kyori.adventure.text.Component;

import java.util.Optional;

public class VelocitySenderFactory implements ControlXSenderFactory<CommandSource> {

    private final ProxyServer server;

    public VelocitySenderFactory(ControlXVelocityPlugin plugin) {
        this.server = plugin.getBoostrap().getProxy();
    }

    @Override
    public String getName(CommandSource sender) {
        if (sender instanceof Player) {
            return ((Player) sender).getUsername();
        }

        return "Console";
    }

    @Override
    public void sendMessage(CommandSource sender, Component message) {
        sender.sendMessage(message);
    }

    @Override
    public boolean hasPermission(CommandSource sender, String permission) {
        return sender.hasPermission(permission);
    }

    @Override
    public boolean isConsole(CommandSource sender) {
        return sender instanceof ConsoleCommandSource;
    }

    @Override
    public Optional<? extends CommandSource> getSenderFromName(String name) {
        if (name.equals("CONTROLX_CONSOLE_COMMAND_SENDER")) {
            return Optional.of(server.getConsoleCommandSource());
        }

        return server.getPlayer(name);
    }

}
