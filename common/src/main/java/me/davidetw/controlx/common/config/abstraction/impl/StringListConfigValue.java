package me.davidetw.controlx.common.config.abstraction.impl;

import me.davidetw.controlx.common.config.abstraction.BaseConfigValue;
import me.davidetw.controlx.common.config.abstraction.placeholder.ConfigColourable;
import me.davidetw.controlx.common.config.abstraction.placeholder.ConfigPlaceholder;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;

import java.util.ArrayList;
import java.util.List;

public final class StringListConfigValue extends BaseConfigValue<List<String>> implements ConfigPlaceholder, ConfigColourable {

    public StringListConfigValue(List<String> defaultValue) {
        super(defaultValue);
    }

    public StringListConfigValue(String path, List<String> defaultValue) {
        super(path, defaultValue, adapter -> adapter.getStringList(path, defaultValue));
    }

    @Override
    public void replacePlaceholder(String placeholder, String value) {
        List<String> newValue = new ArrayList<>(currentValue.size());

        currentValue.forEach(line -> newValue.add(line
                .replace("%" + placeholder + "%", value))
        );

        currentValue = newValue;
    }

    @Override
    public void applyColor(ControlXBootstrap bootstrap) {
        currentValue = bootstrap.colorize(currentValue);
    }

}
