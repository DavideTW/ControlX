package me.davidetw.controlx.bukkit;

import me.davidetw.controlx.bukkit.commands.MainCommand;
import me.davidetw.controlx.bukkit.commands.TabComplete;
import me.davidetw.controlx.bukkit.events.*;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.file.Language;
import me.davidetw.controlx.bukkit.manager.LocationManager;
import me.davidetw.controlx.bukkit.utils.Utils;

import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;

public class ControlXBukkit extends JavaPlugin {

    private FileManager fileManager;
    private PluginMessage pluginMessage;
    private LocationManager locationManager;

    private final HashMap<String,String> controlled = new HashMap<>();
    private final HashMap<String,Boolean> controlledClick = new HashMap<>();

    private static boolean isNewVersion = false;

    @Override
    public void onEnable() {
        createLoad();
        registerListener();
        registerCommands();
        sendInfo();
        checkVersion();
    }

    private void checkVersion() {
        isNewVersion = (Bukkit.getVersion().contains("1.16") || Bukkit.getVersion().contains("1.17"));
    }

    @Override
    public void onDisable() {
        sendInfo();
        getServer().getMessenger().unregisterIncomingPluginChannel(this,"controlx:control");
        getServer().getMessenger().unregisterIncomingPluginChannel(this,"controlx:finish");
        locationManager.saveLocations();
    }

    private void sendInfo(){
        Bukkit.getConsoleSender().sendMessage((Utils.color("   ____            _             ___  __")));
        Bukkit.getConsoleSender().sendMessage((Utils.color("  / ___|___  _ __ | |_ _ __ ___ | \\ \\/ /")));
        Bukkit.getConsoleSender().sendMessage((Utils.color(" | |   / _ \\| '_ \\| __| '__/ _ \\| |\\  / ")));
        Bukkit.getConsoleSender().sendMessage((Utils.color(" | |__| (_) | | | | |_| | | (_) | |/  \\ ")));
        Bukkit.getConsoleSender().sendMessage((Utils.color("  \\____\\___/|_| |_|\\__|_|  \\___/|_/_/\\_\\")));
        Bukkit.getConsoleSender().sendMessage((Utils.color("")));
        Bukkit.getConsoleSender().sendMessage(Utils.color("&3Authors &8» &5TWProject &8[&fv" + getDescription().getVersion() + "&8]"));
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

        locationManager = new LocationManager(this);
    }

    private void registerCommands() {
        PluginCommand command = getCommand("controlx");
        command.setExecutor(new MainCommand(this));
        command.setTabCompleter(new TabComplete(this));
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
        if (Language.ENABLE_DAMAGE_BY_ENTITY){
            getServer().getPluginManager().registerEvents(new EntityDamageByEntity(this),this);
        }
        if (Language.ENABLE_DAMAGE){
            getServer().getPluginManager().registerEvents(new EntityDamage(this),this);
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

    public LocationManager getLocationManager() { return locationManager; }

    public static boolean isNewVersion() { return isNewVersion; }
}
