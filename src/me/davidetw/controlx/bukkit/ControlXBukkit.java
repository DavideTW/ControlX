package me.davidetw.controlx.bukkit;

import me.davidetw.controlx.bukkit.commands.MainCommand;
import me.davidetw.controlx.bukkit.events.Interact;
import me.davidetw.controlx.bukkit.events.PlayerMove;
import me.davidetw.controlx.bukkit.events.PluginMessage;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.file.Language;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;

public class ControlXBukkit extends JavaPlugin {

    private FileManager fileManager;
    private List<String> controlled = new ArrayList<>();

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
        getServer().getMessenger().registerIncomingPluginChannel(this, "controlx:control", new PluginMessage(fileManager,this));
        if (Language.ENABLE_MOVE){
            getServer().getPluginManager().registerEvents(new PlayerMove(this),this);
        }
        if (Language.ENABLE_INTERACT){
            getServer().getPluginManager().registerEvents(new Interact(this),this);
        }
    }

    @Override
    public void onDisable() {

    }

    public List<String> getControlled() { return controlled; }
}
