package me.davidetw.controlx.common.plugin;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.config.FileManager;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;
import me.davidetw.controlx.common.scheduler.PluginScheduler;

import java.io.File;

public interface ControlXPlugin {

    ControlXBoostrap getBoostrap();

    PluginScheduler getScheduler();

    FileManager getFileManager();

    CommandManager getCommandManager();

    File getPluginFolder();

}
