package me.davidetw.controlx.bungee.file;

import com.google.common.io.ByteStreams;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

import java.io.*;

public class FileManager { //TODO: Language from config en it

    private final Plugin plugin;

    private Configuration config;
    private File configFile;
    public static ConfigurationProvider configProvider = ConfigurationProvider.getProvider(YamlConfiguration.class);

    private File messagesFile;
    public static ConfigurationProvider messagesProvider = ConfigurationProvider.getProvider(YamlConfiguration.class);

    private Configuration count;
    private File countFile;
    public static ConfigurationProvider countProvider = ConfigurationProvider.getProvider(YamlConfiguration.class);

    public FileManager(Plugin plugin){
        this.plugin = plugin;
    }

    public void createFile() {

        File folder = new File(plugin.getDataFolder().getPath());
        if (!folder.exists()) {
            folder.mkdir();
        }

        if (Language.SAVE_CONTROL){
            File playersFolder= new File("plugins/ControlX/users");
            if (!playersFolder.exists()) {
                playersFolder.mkdir();
            }
        }

        configFile = new File(plugin.getDataFolder(), "config.yml");
        messagesFile = new File(plugin.getDataFolder(), "messages.yml");
        countFile = new File(plugin.getDataFolder(), "count.yml");

        if (!configFile.exists()) {
            try {
                configFile.createNewFile();
                try (InputStream is = plugin.getResourceAsStream("bungee/config.yml");
                     OutputStream os = new FileOutputStream(configFile)) {
                    ByteStreams.copy(is, os);
                }
            } catch (IOException e) {
                throw new RuntimeException("Unable to create configuration file", e);
            }
        }

        if (!messagesFile.exists()) {
            try {
                messagesFile.createNewFile();
                try (InputStream is = plugin.getResourceAsStream("bungee/messages.yml");
                     OutputStream os = new FileOutputStream(messagesFile)) {
                    ByteStreams.copy(is, os);
                }
            } catch (IOException e) {
                throw new RuntimeException("Unable to create configuration file", e);
            }
        }

        if (Language.CONTROL_STAFFER_COUNT){
            if (!countFile.exists()) {
                try {
                    countFile.createNewFile();
                    try (InputStream is = plugin.getResourceAsStream("bungee/count.yml");
                         OutputStream os = new FileOutputStream(countFile)) {
                        ByteStreams.copy(is, os);
                    }
                } catch (IOException e) {
                    throw new RuntimeException("Unable to create configuration file", e);
                }
            }
        }

    }

    public void saveCount() throws IOException {
        countProvider.save(count, countFile);
    }

    public void loadCount() throws IOException {
        count = countProvider.load(countFile);
    }

    public void saveConfig() throws IOException {
        configProvider.save(config, configFile);
    }

    public void loadFile() throws IOException {
        config = configProvider.load(configFile);
        Configuration messages = messagesProvider.load(messagesFile);
        Language.loadConfig(config);
        Language.loadMessages(messages);
    }

    public Configuration getConfig(){
        return config;
    }

    public Configuration getCount(){
        return count;
    }
}
