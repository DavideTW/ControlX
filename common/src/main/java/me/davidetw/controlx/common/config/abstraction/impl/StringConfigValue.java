package me.davidetw.controlx.common.config.abstraction.impl;

import me.davidetw.controlx.common.config.abstraction.BaseConfigValue;
import me.davidetw.controlx.common.config.abstraction.placeholder.ConfigPlaceholder;

public final class StringConfigValue extends BaseConfigValue<String> implements ConfigPlaceholder {

    public StringConfigValue(String defaultValue) {
        super(defaultValue);
    }

    public StringConfigValue(String path, String defaultValue) {
        super(path, defaultValue, adapter -> adapter.getString(path, defaultValue));
    }

    @Override
    public void replacePlaceholder(String placeholder, String value) {
        currentValue = currentValue.replace("%" + placeholder + "%", value);
        currentValue = currentValue.replace("&", "§"); // TODO: Vedere se riuscire a chiamare ControlXBootstrap#colorize
    }

}
