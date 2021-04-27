package me.davidetw.controlx.bungee.file;

import com.google.common.io.ByteStreams;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

import java.io.*;

public class FileManager {

    private final Plugin plugin;
    private final ConfigurationProvider configProvider;

    private Configuration config;
    private File configFile;

    private File messagesFile;

    private Configuration count;
    private File countFile;

    public FileManager(Plugin plugin){
        this.plugin = plugin;
        this.configProvider = ConfigurationProvider.getProvider(YamlConfiguration.class);
    }

    public void createConfig() {

        File folder = new File(plugin.getDataFolder().getPath());
        if (!folder.exists()) {
            folder.mkdir();
        }

        configFile = createFile("config","bungee/config",true);
    }

    public void createCount(){

        if (Language.SAVE_CONTROL){
            File playersFolder = new File("plugins/ControlX/users");
            if (!playersFolder.exists()) {
                playersFolder.mkdir();
            }
        }

        countFile = createFile("count","bungee/count",false);
    }

    public void createMessages(String lang){
        messagesFile = createFile("messages","bungee/messages_" + lang,true);
    }

    private File createFile(String fileName,String fileLocation,boolean loadFromJar){
        File file = new File(plugin.getDataFolder(), fileName + ".yml");

        if (!file.exists()) {
            try {
                file.createNewFile();
                if (loadFromJar){
                    try (InputStream is = plugin.getResourceAsStream(fileLocation +  ".yml");
                         OutputStream os = new FileOutputStream(file)) {
                        ByteStreams.copy(is, os);
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException("Unable to create configuration file ", e);
            }
        }

        return file;
    }

    public void saveCount() throws IOException {
        configProvider.save(count, countFile);
    }

    public void loadCount() throws IOException {
        count = configProvider.load(countFile);
    }

    public void saveConfig() throws IOException {
        configProvider.save(config, configFile);
    }

    public void loadConfig() throws IOException {
        config = configProvider.load(configFile);
        Language.loadConfig(config);
    }

    public void loadMessage() throws IOException {
        Configuration messages = configProvider.load(messagesFile);
        Language.loadMessages(messages);
    }

    public Configuration getConfig(){ return config; }

    public Configuration getCount(){
        return count;
    }
}
