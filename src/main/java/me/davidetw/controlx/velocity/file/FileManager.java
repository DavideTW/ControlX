package me.davidetw.controlx.velocity.file;

import com.google.common.io.ByteStreams;
import me.davidetw.controlx.velocity.ControlXVelocity;
import org.yaml.snakeyaml.Yaml;

import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.Map;

public class FileManager {

    private final ControlXVelocity plugin;
    private InputStream inputStream;

    private Map<String,Object> config;
    private Path configFile;
    private Path messagesFile;
    private Map<String,Object> count;
    private Path countFile;

    public FileManager(ControlXVelocity plugin){
        this.plugin = plugin;
    }

    public void createConfig() {

        File folder = new File("plugins/" +  plugin.getData().toFile().getName());
        if (!folder.exists()) {
            folder.mkdir();
        }

        configFile = createFile("config","bungee/config");
    }

    public void createCount(){

        if (Language.SAVE_CONTROL){
            File playersFolder = new File("plugins/controlx/users");
            if (!playersFolder.exists()) {
                playersFolder.mkdir();
            }
        }

        countFile = createFile("count","bungee/count");
    }

    public void createMessages(String lang){
        messagesFile = createFile("messages","bungee/messages_" + lang);
    }

    private Path createFile(String fileName, String fileLocation){
        Path path = Paths.get("plugins/controlx/" + fileName + ".yml");

        if (!path.toFile().exists()) {
            try {
                path.toFile().createNewFile();
                try (InputStream is = getClass().getClassLoader().getResourceAsStream(fileLocation +  ".yml");
                     OutputStream os = new FileOutputStream(path.toFile())) {
                    ByteStreams.copy(is, os);
                }
            } catch (IOException e) {
                throw new RuntimeException("Unable to create configuration file ", e);
            }
        }

        return path;
    }

    public void saveCount(Map<String, Object> data) throws IOException {
        Yaml yaml = new Yaml();
        PrintWriter writer = new PrintWriter(countFile.toFile());
        yaml.dump(data, writer);
    }

    public void loadCount() throws IOException {
        inputStream = new FileInputStream(countFile.toFile());
        Yaml yaml = new Yaml();
        count = yaml.load(inputStream);
    }

    public void saveConfig(Yaml yaml, Map<String, Object> data, PrintWriter writer) {
        yaml.dump(data, writer);
    }

    public void loadConfig() throws IOException {
        inputStream = new FileInputStream(configFile.toFile());
        Yaml yaml = new Yaml();
        config = yaml.load(inputStream);
        Language.loadConfig(config);
    }

    public void loadMessage() throws IOException {
        inputStream = new FileInputStream(messagesFile.toFile());
        Yaml yaml = new Yaml();
        Language.loadMessages(yaml.load(inputStream));
    }

    public Map<String,Object> getConfig() {
        return config;
    }

    public Map<String,Object> getCount() {
        return count;
    }

    public LinkedHashMap<String,Object> getAmount() {
        return ((LinkedHashMap<String,Object>)getCount().get("amount"));
    }
}
