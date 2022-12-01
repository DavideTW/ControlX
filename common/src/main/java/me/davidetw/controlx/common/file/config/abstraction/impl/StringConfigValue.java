package me.davidetw.controlx.common.file.config.abstraction.impl;

import me.davidetw.controlx.common.file.config.abstraction.BaseConfigValue;

public final class StringConfigValue extends BaseConfigValue<String> {

    public StringConfigValue(String defaultValue) {
        super(defaultValue);
    }

    public StringConfigValue(String path, String defaultValue) {
        super(path, defaultValue, adapter -> adapter.getString(path));
    }
}
