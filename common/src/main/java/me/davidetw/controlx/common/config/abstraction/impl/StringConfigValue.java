package me.davidetw.controlx.common.config.abstraction.impl;

import me.davidetw.controlx.common.config.abstraction.BaseConfigValue;
import me.davidetw.controlx.common.config.abstraction.placeholder.ConfigPlaceholder;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;

public final class StringConfigValue extends BaseConfigValue<String> implements ConfigPlaceholder {

    public StringConfigValue(String defaultValue) {
        super(defaultValue);
    }

    public StringConfigValue(String path, String defaultValue) {
        super(path, defaultValue, adapter -> adapter.getString(path, defaultValue));
    }

    @Override
    public void replacePlaceholder(ControlXBootstrap bootstrap, String placeholder, String value) {
        currentValue = bootstrap.colorize(currentValue.replace("%" + placeholder + "%", value));
    }

}
