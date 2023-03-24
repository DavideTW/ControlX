package me.davidetw.controlx.common.bukkit.commands.impl;

import me.davidetw.controlx.common.bukkit.config.BukkitLanguage;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.config.FileManager;
import me.davidetw.controlx.common.sender.ControlXSender;

public final class ReloadSubCommand extends AbstractControlXCommand {

    private final FileManager fileManager;
    private final LocationManager locationManager;

    public ReloadSubCommand(BukkitControlXPlugin plugin) {
        super("reload", "controlx.reload", "", "Reload the plugin", false);

        this.fileManager = plugin.getFileManager();
        this.locationManager = plugin.getLocationManager();
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        fileManager.load();
        locationManager.saveLocations();
        locationManager.loadLocations();

        sender.sendMessage(BukkitLanguage.RELOADED.getValue());
    }

}
