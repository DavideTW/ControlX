package me.davidetw.controlx.spigot.adapter;

import me.davidetw.controlx.common.config.abstraction.object.FastCommand;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.nio.file.Path;
import java.util.List;

public final class SpigotConfigAdapter implements ConfigAdapter {

    private final FileConfiguration configuration;

    public SpigotConfigAdapter(Path path) {
        configuration = YamlConfiguration.loadConfiguration(path.toFile());
    }

    @Override
    public boolean getBoolean(String path, boolean def) {
        return configuration.getBoolean(path, def);
    }

    @Override
    public String getString(String path, String def) {
        return configuration.getString(path, def);
    }

    @Override
    public List<String> getStringList(String path, List<String> def) {
        List<String> value = configuration.getStringList(path);
        if (value.isEmpty()) value = def;

        return value;
    }

    @Override
    public int getInt(String path, int def) {
        return configuration.getInt(path, def);
    }

    @Override
    public FastCommand getFastCommand(String path, FastCommand def) {
        return null;
    }

    @Override
    public List<FastCommand> getList(String path, List<FastCommand> def) {
        return null;
    }

}
