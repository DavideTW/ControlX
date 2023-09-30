package me.davidetw.controlx.bungee.factory;

import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import me.davidetw.controlx.bungee.ControlXBungeePlugin;
import net.kyori.adventure.platform.bungeecord.BungeeAudiences;
import net.kyori.adventure.text.Component;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;

import java.util.Optional;

public final class BungeeSenderFactory implements ControlXSenderFactory<CommandSender> {

    private final ProxyServer server;
    private final BungeeAudiences audiences;

    public BungeeSenderFactory(ControlXBungeePlugin plugin) {
        this.server = plugin.getBoostrap().getProxy();
        this.audiences = BungeeAudiences.create(plugin.getBoostrap());
    }

    @Override
    public String getName(CommandSender sender) {
        if (isConsole(sender)) {
            return "Console";
        }

        return sender.getName();
    }

    @Override
    public void sendMessage(CommandSender sender, Component message) {
        audiences.sender(sender).sendMessage(message);
    }

    @Override
    public boolean hasPermission(CommandSender sender, String permission) {
        return sender.hasPermission(permission);
    }

    @Override
    public boolean isConsole(CommandSender sender) {
        return !(sender instanceof ProxiedPlayer);
    }

    @Override
    public Optional<? extends CommandSender> getSenderFromName(String name) {
        return Optional.ofNullable(server.getPlayer(name));
    }

    @Override
    public void close() {
        audiences.close();
    }

}
