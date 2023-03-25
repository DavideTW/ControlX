package me.davidetw.controlx.common.plugin;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.config.FileManager;
import me.davidetw.controlx.common.control.ControlManager;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.scheduler.PluginScheduler;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;

import java.util.Collection;

public interface ControlXPlugin {

    ControlXBootstrap getBoostrap();

    PluginScheduler getScheduler();

    FileManager getFileManager();

    CommandManager<?> getCommandManager();

    ControlManager getControlManager();

    ControlXSenderFactory<?> getSenderFactory();

    ControlXSender getConsoleSender();

    Collection<ControlXSender> getOnlineSenders();

}
