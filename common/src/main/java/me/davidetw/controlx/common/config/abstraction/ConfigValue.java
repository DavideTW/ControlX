package me.davidetw.controlx.common.config.abstraction;

import me.davidetw.controlx.common.config.adapter.ConfigAdapter;

public interface ConfigValue<T> {

    void loadValue(ConfigAdapter adapter);

    T getValue();

}
