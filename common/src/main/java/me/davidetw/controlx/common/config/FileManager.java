package me.davidetw.controlx.common.config;

import java.io.File;
import java.util.List;

public interface FileManager {

    List<String> getFilesName();

    void createFiles();

    void createFile(File file);

    void copyFile(String sourceLocation, File destination);

    void load();

    File getFileFromName(String name);

}


