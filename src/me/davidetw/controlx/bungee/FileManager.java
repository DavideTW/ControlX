package me.davidetw.controlx.bungee;

import me.davidetw.controlx.bungee.utils.Language;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class FileManager {

    private final Plugin plugin;

    private Configuration config;
    private File configFile;
    public static ConfigurationProvider configProvider = ConfigurationProvider.getProvider(YamlConfiguration.class);

    private Configuration messages;
    private File messagesFile;
    public static ConfigurationProvider messagesProvider = ConfigurationProvider.getProvider(YamlConfiguration.class);

    private Configuration count;
    private File countFile;
    public static ConfigurationProvider countProvider = ConfigurationProvider.getProvider(YamlConfiguration.class);

    public FileManager(Plugin plugin){
        this.plugin = plugin;
    }

    public void createFile() throws IOException {

        File folder = new File(plugin.getDataFolder().getPath());
        if (!folder.exists()) {
            folder.mkdir();
        }

        configFile = new File(plugin.getDataFolder(), "config.yml");
        messagesFile = new File(plugin.getDataFolder(), "messages.yml");

        if (!configFile.exists()) {
            configFile.createNewFile();
        }

        if (!messagesFile.exists()) {
            messagesFile.createNewFile();
        }

        config = configProvider.load(configFile);

        Language.createConfig(config);

        saveConfig();

        messages = messagesProvider.load(messagesFile);

        Language.createMessages(messages);

        messagesProvider.save(messages, messagesFile);
    }

    public void createCount() throws IOException{
        countFile = new File(plugin.getDataFolder(), "count.yml");

        if (!countFile.exists()) {
            countFile.createNewFile();
        }

        count = countProvider.load(countFile);

        countProvider.save(count, countFile);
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
        messages = messagesProvider.load(messagesFile);
        Language.loadConfig(config);
        Language.loadMessages(messages);
    }

    public Configuration getConfig(){
        return config;
    }

    public Configuration getMessages(){
        return messages;
    }

    public Configuration getCount(){
        return count;
    }
}
