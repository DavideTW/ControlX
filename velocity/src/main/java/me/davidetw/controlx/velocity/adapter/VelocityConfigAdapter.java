package me.davidetw.controlx.velocity.adapter;

import com.google.common.base.Splitter;
import me.davidetw.controlx.common.config.abstraction.object.FastCommand;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import ninja.leaping.configurate.ConfigurationNode;
import ninja.leaping.configurate.yaml.YAMLConfigurationLoader;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public final class VelocityConfigAdapter implements ConfigAdapter {

    private final ConfigurationNode root;

    public VelocityConfigAdapter(Path path) {
        YAMLConfigurationLoader loader = YAMLConfigurationLoader
                .builder()
                .setPath(path)
                .build();

        try {
            root = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private ConfigurationNode resolvePath(String path) {
        if (this.root == null) {
            throw new RuntimeException("Config is not loaded yet.");
        }

        return this.root.getNode(Splitter.on('.').splitToList(path).toArray());
    }

    @Override
    public boolean getBoolean(String path, boolean def) {
        return resolvePath(path).getBoolean(def);
    }

    @Override
    public String getString(String path, String def) {
        return resolvePath(path).getString(def);
    }

    @Override
    public List<String> getStringList(String path, List<String> def) {
        ConfigurationNode node = resolvePath(path);
        if (node.isVirtual() || !node.isList()) {
            return def;
        }

        return node.getList(Object::toString);
    }

    @Override
    public int getInt(String path, int def) {
        return resolvePath(path).getInt(def);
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
