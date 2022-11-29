package me.davidetw.controlx.common.file.config.adapter;

public interface ConfigAdapter {

    boolean getBoolean(String path);

    String getString(String path);

    int getInt(String path);

}
