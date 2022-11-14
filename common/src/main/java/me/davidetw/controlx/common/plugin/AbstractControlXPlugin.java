package me.davidetw.controlx.common.plugin;

import me.davidetw.controlx.common.bootstrap.ControlXBoostrap;
import me.davidetw.controlx.common.file.FileManager;

public abstract class AbstractControlXPlugin implements ControlXPlugin {

    protected ControlXBoostrap boostrap;
    protected FileManager fileManager;
    // private License license;

    public AbstractControlXPlugin(ControlXBoostrap boostrap) {
        this.boostrap = boostrap;
    }

    // TODO: Creare interfaccia "Module" per gestire #load, #enable, #disable, #reload ... ?
    public void load() {
        loadMetrics();

        // https://github.com/LuckPerms/LuckPerms/blob/master/common/src/main/java/me/lucko/luckperms/common/plugin/AbstractLuckPermsPlugin.java#L116
    }

    public void enable() {
        sendInfo();
    }

    private void sendInfo() {
        boostrap.sendConsoleMessage("   ____            _             ___  __");
        boostrap.sendConsoleMessage("  / ___|___  _ __ | |_ _ __ ___ | \\ \\/ /");
        boostrap.sendConsoleMessage(" | |   / _ \\| '_ \\| __| '__/ _ \\| |\\  / ");
        boostrap.sendConsoleMessage(" | |__| (_) | | | | |_| | | (_) | |/  \\ ");
        boostrap.sendConsoleMessage("  \\____\\___/|_| |_|\\__|_|  \\___/|_/_/\\_\\");
        boostrap.sendConsoleMessage("");
        boostrap.sendConsoleMessage("&3Authors &8» &5" + String.join(" ", getAuthors()) + " &8[&fv" + getVersion() + "&8]");
    }

    @Override
    public ControlXBoostrap getBoostrap() {
        return boostrap;
    }
}
