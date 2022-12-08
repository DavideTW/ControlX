package me.davidetw.controlx.common.config.adapter;

import java.io.File;

public abstract class AbstractConfigAdapter implements ConfigAdapter {

    protected final File file;

    public AbstractConfigAdapter(File file) {
        this.file = file;
    }
}

