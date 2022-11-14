package me.davidetw.controlx.common.plugin;

import me.davidetw.controlx.common.bootstrap.ControlXBoostrap;
import me.davidetw.controlx.common.file.FileManager;
import me.davidetw.controlx.common.scheduler.PluginScheduler;

import java.io.File;

public interface ControlXPlugin {

    ControlXBoostrap getBoostrap();

    PluginScheduler getScheduler();

    void loadMetrics();

    FileManager getFileManager();

    File getPluginFolder();

    default String getVersion() {
        return "1.2.0";
    }

    default String[] getAuthors() { // TODO: vedere se lasciare nel plugin o spostare nel boostrap
        return new String[] {
                "DavideTW",
                "RobyFasa"
        };
    }

}
