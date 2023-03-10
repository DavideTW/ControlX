package me.davidetw.controlx.common.plugin;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.config.BaseFileManager;
import me.davidetw.controlx.common.config.FileManager;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import me.davidetw.controlx.common.platform.proxy.license.License;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;

import java.nio.file.Path;
import java.util.Map;

public abstract class AbstractControlXPlugin implements ControlXPlugin {

    private FileManager fileManager;
    private CommandManager commandManager;

    private License license;

    // TODO: Creare interfaccia "Module" per gestire #load, #enable, #disable, #reload ... ?
    public final void load() {
        getBoostrap().loadMetrics();

        fileManager = new BaseFileManager(this);
        fileManager.load();

        license = new License(this);
    }

    public final void enable() {
        // TODO: Spostare in solo ProxyControlX
        sendInfo();
        if (!license.checkLicense() && !license.checkInfo()) return;

        setupPlatformType();

        commandManager = provideCommandManager();
        commandManager.load();

        registerCommands();
        registerListeners();
    }

    public final void disable() {
        // fileManager.disable(); // TODO: salvataggio informazioni su file, controlli, count ecc

        sendInfo();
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
    protected abstract void setupPlatformType();

    public abstract Map<Class<?>, String> getConfigClassFileMap();

    public abstract String getConfigPrefix();

    protected abstract CommandManager provideCommandManager();

    // Platform implementation methods
    public abstract ConfigAdapter provideConfigAdapter(Path configFile);

    protected abstract void registerCommands();

    protected abstract void registerListeners();

    @Override
    public final FileManager getFileManager() {
        return fileManager;
    }

    @Override
    public final CommandManager getCommandManager() {
        return commandManager;
    }

}
