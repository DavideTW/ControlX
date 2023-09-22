package me.davidetw.controlx.spigot;

import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.plugin.description.ControlXPluginDescription;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public final class ControlXSpigotBootstrap extends JavaPlugin implements ControlXBootstrap {

    private final ControlXSpigotPlugin plugin;

    public ControlXSpigotBootstrap() {
        plugin = new ControlXSpigotPlugin(this);
    }

    @Override
    public void onLoad() {
        plugin.load();
    }

    @Override
    public void onEnable() {
        plugin.enable();
    }

    @Override
    public void onDisable() {
        plugin.disable();
    }

    @Override
    public ControlXPluginDescription getControlXDescription() {
        PluginDescriptionFile description = getDescription();

        return new ControlXPluginDescription(description.getName(), description.getVersion());
    }

    @Override
    public File getBaseFolder() {
        return getDataFolder();
    }

    @Override
    public String colorize(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }

    @Override
    public String strip(String message) {
        return ChatColor.stripColor(message);
    }

    @Override
    public boolean isPlayerOnline(String playerName) {
        Player player = Bukkit.getPlayer(playerName);

        return player != null && player.isOnline();
    }

    @Override
    public void executeConsoleCommand(String command) {
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);
    }

    @Override
    public void sendConsoleMessage(String... messages) {
        for (String message : messages) {
            Bukkit.getConsoleSender().sendMessage(colorize(message));
        }
    }

}
