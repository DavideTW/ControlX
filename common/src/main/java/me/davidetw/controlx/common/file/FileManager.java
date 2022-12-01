package me.davidetw.controlx.common.file;

import java.io.File;

public interface FileManager {

    void createFiles();

    void createFile(File file);

    void copyFile(String sourceLocation, File destination);

    void load();

    File getFileFromName(String name);
}


