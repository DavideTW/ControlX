package me.davidetw.controlx.bukkit.file;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class FileManager {

    private final ControlXBukkit instance;

    public FileManager(ControlXBukkit instance) {
        this.instance = instance;
    }

    private FileConfiguration messagesFileManager;
    private FileConfiguration locationFileManager;
    private FileConfiguration guiFileManager;

    public void loadFile(){
        File guiFile = new File(instance.getDataFolder(), "gui.yml");
        File messagesFile = new File(instance.getDataFolder(), "messages.yml");
        try {
            messagesFileManager.load(messagesFile);
            if (Language.GUI_HACKER || Language.GUI_STAFFER){
                guiFileManager.load(guiFile);
            }
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
            return;
        }
        Language.loadConfig(instance.getConfig());
        Language.loadMessages(messagesFileManager);
    }

    public void createMessagesFileManager() {
        File messagesFile = new File(instance.getDataFolder(), "messages.yml");
        if (!messagesFile.exists()) {
            messagesFile.getParentFile().mkdir();
            instance.saveResource("messages.yml", false);
        }

        messagesFileManager = new YamlConfiguration();
        try {
            messagesFileManager.load(messagesFile);
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
    }

    public void createGuiFileManager() {
        File guiFile = new File(instance.getDataFolder(), "gui.yml");
        if (!guiFile.exists()) {
            guiFile.getParentFile().mkdir();
            instance.saveResource("gui.yml", false);
        }

        guiFileManager = new YamlConfiguration();
        try {
            guiFileManager.load(guiFile);
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
    }

    public void createLocationFileManager() {
        File locationFile = new File(instance.getDataFolder(), "location.yml");
        if (!locationFile.exists()) {
            locationFile.getParentFile().mkdir();
            instance.saveResource("location.yml", false);
        }

        locationFileManager = new YamlConfiguration();
        try {
            locationFileManager.load(locationFile);
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
    }

    public void saveLocation() {
        File locationFile = new File(instance.getDataFolder(), "location.yml");
        try {
            locationFileManager.save(locationFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public FileConfiguration getLocationFileManager() { return locationFileManager; }

    public FileConfiguration getMessagesFileManager() {
        return messagesFileManager;
    }

    public FileConfiguration getGuiFileManager() { return guiFileManager; }
}
