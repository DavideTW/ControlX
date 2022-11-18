package me.davidetw.controlx.common.plugin;

import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;
import me.davidetw.controlx.common.license.License;

public abstract class AbstractControlXPlugin implements ControlXPlugin {

    private final ControlXBoostrap boostrap;
    private License license;

    public AbstractControlXPlugin(ControlXBoostrap boostrap) {
        this.boostrap = boostrap;
    }

    // TODO: Creare interfaccia "Module" per gestire #load, #enable, #disable, #reload ... ?
    public final void load() {
        loadMetrics();
        setupConfigAdapter();
        license = new License(this);
        // https://github.com/LuckPerms/LuckPerms/blob/master/common/src/main/java/me/lucko/luckperms/common/plugin/AbstractLuckPermsPlugin.java#L116
    }

    public final void enable() {
        if (!license.checkLicense() && !license.checkInfo()) return; // TODO: Spegnere plugin o solo return?

        sendInfo();
        registerCommands();
        registerListeners();
    }

    private void sendInfo() {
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

    public abstract void loadMetrics();

    public abstract void setupConfigAdapter();

    public abstract void registerCommands();

    public abstract void registerListeners();

    @Override
    public ControlXBoostrap getBoostrap() {
        return boostrap;
    }
}
