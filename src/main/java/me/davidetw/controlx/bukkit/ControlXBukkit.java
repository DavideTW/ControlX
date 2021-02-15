package me.davidetw.controlx.bukkit;

import me.davidetw.controlx.bukkit.commands.MainCommand;
import me.davidetw.controlx.bukkit.commands.TabComplete;
import me.davidetw.controlx.bukkit.events.*;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.file.Language;
import me.davidetw.controlx.bukkit.utils.Utils;

import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;

public class ControlXBukkit extends JavaPlugin {

    private FileManager fileManager;
    private PluginMessage pluginMessage;

    private final HashMap<String,String> controlled = new HashMap<>();
    private final HashMap<String,Boolean> controlledClick = new HashMap<>();

    @Override
    public void onEnable() {
        createLoad();
        registerListener();
        registerCommands();
        sendInfo();
    }

    @Override
    public void onDisable() {
        sendInfo();
        getServer().getMessenger().unregisterIncomingPluginChannel(this,"controlx:control");
        getServer().getMessenger().unregisterIncomingPluginChannel(this,"controlx:finish");
    }

    private void sendInfo(){
        Bukkit.getConsoleSender().sendMessage(Utils.color(""));
        Bukkit.getConsoleSender().sendMessage(Utils.color("&eControlX&bBukkit&8 [&fv" + this.getDescription().getVersion() + "&8]"));
        Bukkit.getConsoleSender().sendMessage(Utils.color("&3Author &8» &5DavideTW &8[&fv" + this.getDescription().getVersion() + "&8]"));
        Bukkit.getConsoleSender().sendMessage(Utils.color(""));
    }

    private void createLoad(){
        if (!getDataFolder().exists()) getDataFolder().mkdir();
        fileManager = new FileManager(this);
        fileManager.createMessagesFileManager();
        fileManager.createConfig();
        fileManager.createLocationFileManager();
        if (Language.GUI_HACKER){
            fileManager.createGuiFileManager();
        }
        fileManager.loadFile();
    }

    private void registerCommands() {
        PluginCommand command = getCommand("controlx");
        command.setExecutor(new MainCommand(this));
        command.setTabCompleter(new TabComplete());
    }

    private void registerListener(){
        pluginMessage = new PluginMessage(this);
        getServer().getMessenger().registerIncomingPluginChannel(this, "controlx:control", pluginMessage);
        getServer().getMessenger().registerIncomingPluginChannel(this, "controlx:finish", pluginMessage);
        getServer().getPluginManager().registerEvents(new PlayerQuit(this),this);
        if (Language.ENABLE_MOVE){
            getServer().getPluginManager().registerEvents(new PlayerMove(this),this);
        }
        if (Language.ENABLE_DROP){
            getServer().getPluginManager().registerEvents(new PlayerDropItem(this),this);
        }
        if (Language.ENABLE_BREAK){
            getServer().getPluginManager().registerEvents(new BlockBreak(this),this);
        }
        if (Language.ENABLE_PLACE){
            getServer().getPluginManager().registerEvents(new BlockPlace(this),this);
        }
        if (Language.ENABLE_DAMAGE){
            getServer().getPluginManager().registerEvents(new EntityDamageByEntity(this),this);
        }
        if (Language.ENABLE_CHAT){
            getServer().getPluginManager().registerEvents(new PlayerChat(this),this);
        }
        if (Language.ENABLE_UNIQUE_CHAT){
            getServer().getPluginManager().registerEvents(new UniqueChat(this),this);
        }
        if (Language.GUI_HACKER){
            getServer().getMessenger().registerOutgoingPluginChannel(this, "controlx:command");
            getServer().getPluginManager().registerEvents(new Inventory(this),this);
        }
    }

    public HashMap<String, Boolean> getControlledClick() { return controlledClick; }

    public HashMap<String,String> getControlled() { return controlled; }

    public FileManager getFileManager() { return fileManager; }

    public PluginMessage getPluginMessage() { return pluginMessage; }
}
