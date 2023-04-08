package me.davidetw.controlx.common.bukkit.commands.impl;

import me.davidetw.controlx.common.bukkit.config.BukkitLanguage;
import me.davidetw.controlx.common.bukkit.gui.GuiManager;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.config.FileManager;
import me.davidetw.controlx.common.sender.ControlXSender;

public final class ReloadSubCommand extends AbstractControlXCommand {

    private final FileManager fileManager;
    private final LocationManager locationManager;
    private final GuiManager guiManager;

    public ReloadSubCommand(BukkitControlXPlugin plugin) {
        super("reload", "controlx.reload", "", "Reload the plugin", false);

        this.fileManager = plugin.getFileManager();
        this.locationManager = plugin.getLocationManager();
        this.guiManager = plugin.getGuiManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        fileManager.load(); // TODO: Reload interface
        locationManager.saveLocations();
        locationManager.loadLocations();
        guiManager.reload();

        sender.sendMessage(BukkitLanguage.RELOADED.getValue());
    }

}
