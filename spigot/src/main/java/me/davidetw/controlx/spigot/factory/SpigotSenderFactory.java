package me.davidetw.controlx.spigot.factory;

import me.davidetw.controlx.common.sender.ControlXSenderFactory;
import me.davidetw.controlx.spigot.ControlXSpigotPlugin;
import net.kyori.adventure.platform.bukkit.BukkitAudiences;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;

import java.util.Optional;

public final class SpigotSenderFactory implements ControlXSenderFactory<CommandSender> {

    private BukkitAudiences audiences;

    public SpigotSenderFactory(ControlXSpigotPlugin plugin) {
        plugin.getScheduler().sync().execute(() -> audiences = BukkitAudiences.create(plugin.getBoostrap()));
    }

    @Override
    public String getName(CommandSender sender) {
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
        return sender instanceof ConsoleCommandSender;
    }

    @Override
    public Optional<? extends CommandSender> getSenderFromName(String name) {
        return Optional.ofNullable(Bukkit.getPlayer(name));
    }

    @Override
    public void close() {
        audiences.close();
    }

}
