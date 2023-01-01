package me.davidetw.controlx.common.plugin;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.config.FileManager;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;
import me.davidetw.controlx.common.scheduler.PluginScheduler;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;

import java.io.File;
import java.util.Collection;

public interface ControlXPlugin {

    ControlXBoostrap getBoostrap();

    PluginScheduler getScheduler();

    FileManager getFileManager();

    CommandManager getCommandManager();

    ControlXSenderFactory<?> getSenderFactory();

    Collection<ControlXSender> getOnlineSenders();

    ControlXSender getConsoleSender();

    File getPluginFolder();

}
