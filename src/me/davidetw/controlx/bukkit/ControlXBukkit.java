package me.davidetw.controlx.bukkit;

import me.davidetw.controlx.bukkit.commands.MainCommand;
import me.davidetw.controlx.bukkit.events.PluginMessage;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.file.Language;
import org.bukkit.plugin.java.JavaPlugin;

public class ControlXBukkit extends JavaPlugin {

    private FileManager fileManager;

    @Override
    public void onEnable() {
        createLoad();
        registerListener();
        registerCommands();
    }

    private void createLoad(){
        fileManager = new FileManager(this);
        fileManager.createMessagesFileManager();
        saveDefaultConfig();
        if (Language.ENABLE_LOCATION){
            fileManager.createLocationFileManager();
        }
        fileManager.loadFile();
    }

    private void registerCommands() {
        getCommand("controlx").setExecutor(new MainCommand(fileManager));
    }

    private void registerListener(){
        getServer().getMessenger().registerIncomingPluginChannel(this, "controlx:control", new PluginMessage(fileManager));
    }

    @Override
    public void onDisable() {

    }
}
