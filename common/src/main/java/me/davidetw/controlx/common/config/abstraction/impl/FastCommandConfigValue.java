package me.davidetw.controlx.common.config.abstraction.impl;

import me.davidetw.controlx.common.config.abstraction.BaseConfigValue;
import me.davidetw.controlx.common.config.abstraction.object.FastCommand;

public final class FastCommandConfigValue extends BaseConfigValue<FastCommand> {

    public FastCommandConfigValue(FastCommand defaultValue) {
        super(defaultValue);
    }

    public FastCommandConfigValue(String path, FastCommand defaultValue) {
        super(path, defaultValue, adapter -> adapter.getFastCommand(path, defaultValue));
    }

}
