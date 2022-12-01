package me.davidetw.controlx.common.file.config.abstraction.impl;

import me.davidetw.controlx.common.file.config.abstraction.BaseConfigValue;

public final class IntegerConfigValue extends BaseConfigValue<Integer> {

    public IntegerConfigValue(Integer defaultValue) {
        super(defaultValue);
    }

    public IntegerConfigValue(String path, Integer defaultValue) {
        super(path, defaultValue, adapter -> adapter.getInt(path));
    }
}
