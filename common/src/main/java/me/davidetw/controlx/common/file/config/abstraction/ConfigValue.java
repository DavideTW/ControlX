package me.davidetw.controlx.common.file.config.abstraction;

import me.davidetw.controlx.common.file.config.adapter.ConfigAdapter;

public interface ConfigValue<T> {

    void loadValue(ConfigAdapter adapter);

    T getValue();
}
