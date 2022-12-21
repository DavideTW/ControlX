package me.davidetw.controlx.common.config.adapter;

import java.io.File;

public abstract class AbstractConfigAdapter implements ConfigAdapter {

    // TODO: vedere se lasciare sta astrazione solo per un file

    protected final File file;

    public AbstractConfigAdapter(File file) {
        this.file = file;
    }
}

