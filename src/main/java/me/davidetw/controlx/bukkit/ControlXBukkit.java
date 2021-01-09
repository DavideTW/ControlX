package me.davidetw.controlx.bukkit;

import me.davidetw.controlx.bukkit.commands.MainCommand;
import me.davidetw.controlx.bukkit.events.*;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.file.Language;
import me.davidetw.controlx.bukkit.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;

public class ControlXBukkit extends JavaPlugin {

    private FileManager fileManager;
    private final HashMap<String,String> controlled = new HashMap<>();
    private final HashMap<String,Boolean> controlledClick = new HashMap<>();

    @Override
    public void onEnable() {
        createLoad();
        registerListener();
        registerCommands();
        Bukkit.getLogger().info(Utils.color(""));
        Bukkit.getLogger().info(Utils.color("&eControlX&bBukkit&8 [&fv" + this.getDescription().getVersion() + "&8]"));
        Bukkit.getLogger().info(Utils.color("&aPlugin abilitato"));
        Bukkit.getLogger().info(Utils.color("&3Autore &8» &5DavideTW"));
        Bukkit.getLogger().info(Utils.color(""));
        Bukkit.getLogger().info(Utils.color("&6Spigot &8» &7https://www.spigotmc.org/members/davidetw.1121928/"));
        Bukkit.getLogger().info(Utils.color("&bTelegram &8» &7https://t.me/DavideTW &f-&7 @DavideTW"));
        Bukkit.getLogger().info(Utils.color(""));
    }

    private void createLoad(){
        fileManager = new FileManager(this);
        fileManager.createMessagesFileManager();
        saveDefaultConfig();
        if (Language.ENABLE_LOCATION){
            fileManager.createLocationFileManager();
        }
        if (Language.GUI_HACKER){
            fileManager.createGuiFileManager();
        }
        fileManager.loadFile();
    }

    private void registerCommands() {
        getCommand("controlx").setExecutor(new MainCommand(this, fileManager));
    }

    private void registerListener(){
        getServer().getMessenger().registerIncomingPluginChannel(this, "controlx:control", new PluginMessage(fileManager,this));
        getServer().getMessenger().registerIncomingPluginChannel(this, "controlx:finish", new PluginMessage(fileManager,this));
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
            if (Language.ENABLE_UNIQUE_CHAT){
                getServer().getPluginManager().registerEvents(new UniqueChat(this),this);
            }
        }
        if (Language.GUI_HACKER){
            getServer().getPluginManager().registerEvents(new InventoryListener(this,fileManager),this);
        }
    }

    @Override
    public void onDisable() {
        Bukkit.getLogger().info(Utils.color(""));
        Bukkit.getLogger().info(Utils.color("&eControlX&bBukkit&8 [&fv" + this.getDescription().getVersion() + "&8]"));
        Bukkit.getLogger().info(Utils.color("&cPlugin disabilitato"));
        Bukkit.getLogger().info(Utils.color("&3Autore &8» &5DavideTW"));
        Bukkit.getLogger().info(Utils.color(""));
        Bukkit.getLogger().info(Utils.color("&6Spigot &8» &7https://www.spigotmc.org/members/davidetw.1121928/"));
        Bukkit.getLogger().info(Utils.color("&bTelegram &8» &7https://t.me/DavideTW &f-&7 @DavideTW"));
        Bukkit.getLogger().info(Utils.color(""));
    }

    public HashMap<String, Boolean> getControlledClick() { return controlledClick; }

    public HashMap<String,String> getControlled() { return controlled; }
}
