package me.davidetw.controlx.common.file;

import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;

import java.io.File;
import java.util.List;

public abstract class AbstractFileManager implements FileManager {

    private final ControlXBoostrap boostrap;
    private final List<String> filesName = List.of(
            "config",
            "messages",
            "count");

    public AbstractFileManager(ControlXBoostrap boostrap) {
        this.boostrap = boostrap;

        createFiles();
        loadFiles();
    }

    @Override
    public void createFiles() {
        File baseFolder = boostrap.getBaseFolder();
        if (!baseFolder.exists()) baseFolder.mkdirs();

        for (String file : filesName) createFile(getFileFromName(file));
    }

    @Override
    public void loadFiles() {
        for (String file : filesName) loadFile(getFileFromName(file));
    }

    @Override
    public File getFileFromName(String name) {
        return new File(boostrap.getBaseFolder(), name + ".yml");
    }
}
