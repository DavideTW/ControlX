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

    public void loadFile(){
        //Language.loadConfig(config);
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

    public FileConfiguration getMessagesFileManager() {
        return messagesFileManager;
    }
}
