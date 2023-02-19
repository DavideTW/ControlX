package me.davidetw.controlx.common.config.adapter;

import me.davidetw.controlx.common.config.abstraction.object.FastCommand;

import java.util.List;

public interface ConfigAdapter {

    boolean getBoolean(String path);

    String getString(String path);

    List<String> getStringList(String path);

    int getInt(String path);

    FastCommand getFastCommand(String path);

    List<FastCommand> getList(String path);

}
