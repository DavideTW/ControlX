package me.davidetw.controlx.bukkit;

import me.davidetw.controlx.bukkit.commands.MainCommand;
import me.davidetw.controlx.bukkit.events.PluginMessage;
import me.davidetw.controlx.bukkit.file.FileManager;
import org.bukkit.plugin.java.JavaPlugin;

public class ControlXBukkit extends JavaPlugin {

    private FileManager fileManager;

    @Override
    public void onEnable() {
        fileManager = new FileManager(this);
        fileManager.createMessagesFileManager();
        fileManager.loadFile();
        registerListener();
        registerCommands();
    }

    private void registerCommands() {
        getCommand("controlx").setExecutor(new MainCommand());
    }

    private void registerListener(){
        getServer().getMessenger().registerIncomingPluginChannel(this, "controlx:control", new PluginMessage());
    }

    @Override
    public void onDisable() {

    }
}
