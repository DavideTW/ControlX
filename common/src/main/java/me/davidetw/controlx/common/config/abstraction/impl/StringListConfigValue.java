package me.davidetw.controlx.common.config.abstraction.impl;

import me.davidetw.controlx.common.config.abstraction.BaseConfigValue;

import java.util.List;

public final class StringListConfigValue extends BaseConfigValue<List<String>> {

    public StringListConfigValue(List<String> defaultValue) {
        super(defaultValue);
    }

    public StringListConfigValue(String path, List<String> defaultValue) {
        super(path, defaultValue, adapter -> adapter.getStringList(path, defaultValue));
    }

}
