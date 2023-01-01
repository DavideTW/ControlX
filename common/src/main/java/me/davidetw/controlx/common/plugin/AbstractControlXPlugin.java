package me.davidetw.controlx.common.plugin;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.config.BaseFileManager;
import me.davidetw.controlx.common.config.FileManager;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import me.davidetw.controlx.common.platform.proxy.license.License;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;
import me.davidetw.controlx.common.sender.ControlXSender;
import me.davidetw.controlx.common.sender.ControlXSenderFactory;

import java.io.File;
import java.util.Map;

public abstract class AbstractControlXPlugin implements ControlXPlugin {

    private FileManager fileManager;
    private CommandManager commandManager;
    private ControlXSenderFactory<?> senderFactory;

    private License license;

    // TODO: Creare interfaccia "Module" per gestire #load, #enable, #disable, #reload ... ?
    public final void load() {
        loadMetrics();

        fileManager = new BaseFileManager(this);
        fileManager.load();

        license = new License(this);
    }

    public final void enable() {
        // TODO: Spostare in solo ProxyControlX
        if (!license.checkLicense() && !license.checkInfo()) return; // TODO: Spegnere plugin o solo return?

        commandManager = provideCommandManager();

        setupPlatformType();
        senderFactory = provideSenderFactory();

        registerCommands();
        registerListeners();

        sendInfo();
    }

    public final void disable() {
        fileManager.disable(); // TODO: salvataggio informazioni su file, controlli, count ecc

        sendInfo();
    }

    private void sendInfo() {
        ControlXBoostrap boostrap = getBoostrap();

        boostrap.sendConsoleMessage("   ____            _             ___  __");
        boostrap.sendConsoleMessage("  / ___|___  _ __ | |_ _ __ ___ | \\ \\/ /");
        boostrap.sendConsoleMessage(" | |   / _ \\| '_ \\| __| '__/ _ \\| |\\  / ");
        boostrap.sendConsoleMessage(" | |__| (_) | | | | |_| | | (_) | |/  \\ ");
        boostrap.sendConsoleMessage("  \\____\\___/|_| |_|\\__|_|  \\___/|_/_/\\_\\");
        boostrap.sendConsoleMessage("");
        boostrap.sendConsoleMessage(
                "&3Authors &8» &5" +
                        String.join(" ", boostrap.getAuthors()) +
                        " &8[&fv" +
                        boostrap.getInternalDescription().getVersion() +
                        "&8]");
    }

    protected abstract void loadMetrics();

    // Platform type abstraction methods
    protected abstract void setupPlatformType();

    public abstract Map<Class<?>, String> getConfigClassFileMap();
    public abstract String getConfigPrefix();
    protected abstract CommandManager provideCommandManager();

    // Platform implementation methods
    public abstract ConfigAdapter provideConfigAdapter(File configFile);
    protected abstract ControlXSenderFactory<?> provideSenderFactory();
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

    @Override
    public final ControlXSenderFactory<?> getSenderFactory() {
        return senderFactory;
    }

    @Override
    public ControlXSender getConsoleSender() {
        // TODO: Non dovrebbe dare problemi visto che la massima lunghezza di un nome è di 16 caratteri
        return getSenderFactory().wrap("CONTROLX_CONSOLE_COMMAND_SENDER");
    }

    @Override
    public final File getPluginFolder() {
        return getBoostrap().getBaseFolder();
    }
}
