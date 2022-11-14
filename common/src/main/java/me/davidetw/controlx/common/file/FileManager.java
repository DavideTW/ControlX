package me.davidetw.controlx.common.file;

import java.io.File;

public interface FileManager {

    void createFiles();

    void loadFiles();

    void createFile(File file);

    void loadFile(File file);

    File getFileFromName(String name);
}


