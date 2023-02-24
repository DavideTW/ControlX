package me.davidetw.controlx.common.config.abstraction.impl;

import me.davidetw.controlx.common.config.abstraction.BaseConfigValue;

public final class BooleanConfigValue extends BaseConfigValue<Boolean> {

    public BooleanConfigValue(Boolean defaultValue) {
        super(defaultValue);
    }

    public BooleanConfigValue(String path, Boolean defaultValue) {
        super(path, defaultValue, adapter -> adapter.getBoolean(path, defaultValue));
    }

}
