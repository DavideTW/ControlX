package me.davidetw.controlx.bungee.file;

import com.google.common.io.ByteStreams;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

import java.io.*;

public class FileManager {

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

    public void createConfig() {

        File folder = new File(plugin.getDataFolder().getPath());
        if (!folder.exists()) {
            folder.mkdir();
        }

        configFile = new File(plugin.getDataFolder(), "config.yml");

        if (!configFile.exists()) {
            try {
                configFile.createNewFile();
                try (InputStream is = plugin.getResourceAsStream("bungee/config.yml");
                     OutputStream os = new FileOutputStream(configFile)) {
                    ByteStreams.copy(is, os);
                }
            } catch (IOException e) {
                throw new RuntimeException("Unable to create configuration file ", e);
            }
        }

    }

    public void createCount(){

        if (Language.SAVE_CONTROL){
            File playersFolder = new File("plugins/ControlX/users");
            if (!playersFolder.exists()) {
                playersFolder.mkdir();
            }
        }

        countFile = new File(plugin.getDataFolder(), "count.yml");

        if (Language.CONTROL_STAFFER_COUNT){
            if (!countFile.exists()) {
                try {
                    countFile.createNewFile();
                    try (InputStream is = plugin.getResourceAsStream("bungee/count.yml");
                         OutputStream os = new FileOutputStream(countFile)) {
                        ByteStreams.copy(is, os);
                    }
                } catch (IOException e) {
                    throw new RuntimeException("Unable to create configuration file ", e);
                }
            }
        }
    }

    public void createMessages(String lang){
        messagesFile = new File(plugin.getDataFolder(), "messages.yml");

        if (!messagesFile.exists()) {
            try {
                messagesFile.createNewFile();
                try (InputStream is = plugin.getResourceAsStream("bungee/messages_" + lang + ".yml");
                     OutputStream os = new FileOutputStream(messagesFile)) {
                    ByteStreams.copy(is, os);
                }
            } catch (IOException e) {
                throw new RuntimeException("Unable to create configuration file ", e);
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

    public void loadConfig() throws IOException {
        config = configProvider.load(configFile);
        Language.loadConfig(config);
    }

    public void loadMessage() throws IOException {
        Configuration messages = messagesProvider.load(messagesFile);
        Language.loadMessages(messages);
    }

    public Configuration getConfig(){ return config; }

    public Configuration getCount(){
        return count;
    }
}
