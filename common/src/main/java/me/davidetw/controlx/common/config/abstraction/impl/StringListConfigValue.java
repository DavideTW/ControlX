package me.davidetw.controlx.common.config.abstraction.impl;

import me.davidetw.controlx.common.config.abstraction.BaseConfigValue;
import me.davidetw.controlx.common.config.abstraction.placeholder.ConfigPlaceholder;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;

import java.util.ArrayList;
import java.util.List;

public final class StringListConfigValue extends BaseConfigValue<List<String>> implements ConfigPlaceholder {

    public StringListConfigValue(List<String> defaultValue) {
        super(defaultValue);
    }

    public StringListConfigValue(String path, List<String> defaultValue) {
        super(path, defaultValue, adapter -> adapter.getStringList(path, defaultValue));
    }

    @Override
    public void replacePlaceholder(ControlXBootstrap bootstrap, String placeholder, String value) {
        List<String> newValue = new ArrayList<>(currentValue.size());

        currentValue.forEach(line -> newValue.add(line
                .replace("%" + placeholder + "%", value))
        );

        currentValue = bootstrap.colorize(newValue);

        // TODO: Vedere se riuscire a chiamare ControlXBootstrap#colorize
    }

}
