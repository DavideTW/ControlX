package me.davidetw.controlx.common.plugin;

import me.davidetw.controlx.common.commands.manager.CommandManager;
import me.davidetw.controlx.common.config.BaseFileManager;
import me.davidetw.controlx.common.config.FileManager;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;

import java.nio.file.Path;
import java.util.Map;

public abstract class AbstractControlXPlugin implements ControlXPlugin {

    private FileManager fileManager;
    private CommandManager<?> commandManager;

    public void load() {
        fileManager = new BaseFileManager(this);
        fileManager.load();
    }

    public void enable() {
        sendInfo();

        setupManagers();

        commandManager = provideCommandManager();
        commandManager.load();

        registerCommands();
        registerListeners();

        registerChannels();
        registerHooks();
    }

    public void disable() {
        sendInfo();

        unregisterChannels();
        unregisterHooks();

        ControlXSenderFactory<?> senderFactory = getSenderFactory();
        if (senderFactory != null) senderFactory.close();
    }

    private void sendInfo() {
        ControlXBootstrap boostrap = getBoostrap();

        boostrap.sendConsoleMessage(
                "   ____            _             ___  __",
                "  / ___|___  _ __ | |_ _ __ ___ | \\ \\/ /",
                " | |   / _ \\| '_ \\| __| '__/ _ \\| |\\  / ",
                " | |__| (_) | | | | |_| | | (_) | |/  \\ ",
                "  \\____\\___/|_| |_|\\__|_|  \\___/|_/_/\\_\\",
                "");
        boostrap.sendConsoleMessage(
                "&3Authors &8» &5" +
                        String.join(" ", boostrap.getAuthors()) +
                        " &8[&fv" +
                        boostrap.getInternalDescription().getVersion() +
                        "&8]"
        );
    }

    // Platform type abstraction methods
    public abstract Map<Class<?>, String> getConfigClassFileMap();

    public abstract String getConfigPrefix();

    public abstract String getNoPermissionMessage();

    public abstract String getOnlyPlayerMessage();

    protected abstract CommandManager<?> provideCommandManager();

    // Platform implementation methods
    public abstract ConfigAdapter provideConfigAdapter(Path configFile);

    protected abstract void setupManagers();

    protected abstract void registerCommands();

    public abstract void registerListeners();

    public abstract void registerChannels();

    public abstract void registerHooks();

    public abstract void unregisterChannels();

    public abstract void unregisterHooks();

    @Override
    public final FileManager getFileManager() {
        return fileManager;
    }

    @Override
    public final CommandManager<?> getCommandManager() {
        return commandManager;
    }

}
