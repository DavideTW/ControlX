package me.davidetw.controlx.common.config.adapter;

import me.davidetw.controlx.common.config.abstraction.object.FastCommand;

import java.util.List;

public interface ConfigAdapter {

    boolean getBoolean(String path, boolean def);

    String getString(String path, String def);

    List<String> getStringList(String path, List<String> def);

    int getInt(String path, int def);

    FastCommand getFastCommand(String path, FastCommand def); // TODO: Usati solo nel proxy

    List<FastCommand> getList(String path, List<FastCommand> def);

}
