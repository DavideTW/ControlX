package me.davidetw.controlx.common.config.abstraction.impl;

import me.davidetw.controlx.common.config.abstraction.BaseConfigValue;
import me.davidetw.controlx.common.config.abstraction.placeholder.ConfigPlaceholder;

public final class StringConfigValue extends BaseConfigValue<String> implements ConfigPlaceholder<StringConfigValue> {

    public StringConfigValue(String defaultValue) {
        super(defaultValue);
    }

    public StringConfigValue(String path, String defaultValue) {
        super(path, defaultValue, adapter -> adapter.getString(path));
    }

    @Override
    public void replaceInternalPlaceholder(String placeholder, String value) {
        currentValue = currentValue.replace("%" + placeholder + "%", value);
    }

    @Override
    public StringConfigValue replacePlaceholder(String placeholder, String value) {
        //  TODO:
        return this;
    }
}
