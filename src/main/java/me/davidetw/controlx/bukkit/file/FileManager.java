package me.davidetw.controlx.bukkit.file;

import com.google.common.io.ByteStreams;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.*;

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
            if (Language.GUI_HACKER){
                guiFileManager.load(guiFile);
            }
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
            return;
        }
        Language.loadConfig(instance.getConfig());
        Language.loadMessages(messagesFileManager);
    }

    public void createConfig() {
        File file = new File(instance.getDataFolder(),"config.yml");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                try (InputStream is = instance.getResource("bukkit/config.yml");
                     OutputStream os = new FileOutputStream(file)) {
                    ByteStreams.copy(is, os);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void createMessagesFileManager() {
        File messagesFile = new File(instance.getDataFolder(), "messages.yml");
        if (!messagesFile.exists()) {
            try {
                messagesFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                try (InputStream is = instance.getResource("bukkit/messages.yml");
                     OutputStream os = new FileOutputStream(messagesFile)) {
                    ByteStreams.copy(is, os);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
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
            try {
                guiFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                try (InputStream is = instance.getResource("bukkit/gui.yml");
                     OutputStream os = new FileOutputStream(guiFile)) {
                    ByteStreams.copy(is, os);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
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
            try {
                locationFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                try (InputStream is = instance.getResource("bukkit/location.yml");
                     OutputStream os = new FileOutputStream(locationFile)) {
                    ByteStreams.copy(is, os);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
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

    public FileConfiguration getGuiFileManager() { return guiFileManager; }
}
