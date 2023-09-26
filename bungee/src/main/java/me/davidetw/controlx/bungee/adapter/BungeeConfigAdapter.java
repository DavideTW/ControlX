package me.davidetw.controlx.bungee.adapter;

import me.davidetw.controlx.common.config.abstraction.model.FastCommand;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public final class BungeeConfigAdapter implements ConfigAdapter {

    private final Configuration configuration;

    public BungeeConfigAdapter(Path path) {
        try {
            this.configuration = ConfigurationProvider.getProvider(YamlConfiguration.class).load(path.toFile());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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
        List<String> stringList = configuration.getStringList(path);

        return stringList.isEmpty() ? def : stringList;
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
