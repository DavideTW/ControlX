package me.davidetw.controlx.common.config.abstraction.impl;

import me.davidetw.controlx.common.config.abstraction.BaseConfigValue;
import me.davidetw.controlx.common.config.abstraction.object.FastCommand;

import java.util.List;

// TODO: Vedere se si riesce a generalizzare sto listConfig
public final class FastCommandListConfigValue extends BaseConfigValue<List<FastCommand>> {

    public FastCommandListConfigValue(List<FastCommand> defaultValue) {
        super(defaultValue);
    }

    public FastCommandListConfigValue(String path, List<FastCommand> defaultValue) {
        super(path, defaultValue, configAdapter -> configAdapter.getList(path, defaultValue));
    }

}

