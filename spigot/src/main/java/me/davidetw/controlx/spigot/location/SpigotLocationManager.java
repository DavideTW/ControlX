package me.davidetw.controlx.spigot.location;

import me.davidetw.controlx.common.bukkit.location.ControlLocation;
import me.davidetw.controlx.common.bukkit.location.LocationManager;
import me.davidetw.controlx.common.config.FileManager;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.spigot.ControlXSpigotPlugin;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.TimeUnit;

public final class SpigotLocationManager implements LocationManager {

    private final ControlXBootstrap bootstrap;
    private final FileManager fileManager;
    private final Map<Integer, ControlLocation> locationList;

    private final File locationFile;

    public SpigotLocationManager(ControlXSpigotPlugin plugin) {
        this.bootstrap = plugin.getBoostrap();
        this.fileManager = plugin.getFileManager();
        this.locationList = new HashMap<>();
        this.locationFile = fileManager.getFileFromName("location");

        plugin.getScheduler().later(this::loadLocations, 1, TimeUnit.SECONDS);
    }

    @Override
    public void loadLocations() {
        fileManager.createFile(locationFile);
        locationList.clear();

        FileConfiguration config = new YamlConfiguration();
        try {
            config.load(locationFile);
        } catch (IOException | InvalidConfigurationException e) {
            bootstrap.sendException("Error while loading location.yml file: ", e);
            return;
        }

        loadLocation(config, "hacker");
        loadLocation(config, "staffer");
    }

    private void loadLocation(ConfigurationSection config, String sectionKey) {
        boolean hacker = sectionKey.equals("hacker");

        if (config.isConfigurationSection(sectionKey)) {
            ConfigurationSection section = config.getConfigurationSection(sectionKey);

            section.getKeys(false).forEach(key -> {
                if (!isInteger(key)) {
                    bootstrap.getPluginLogger().warning(String.format("&cThe key %s does not seem to be an integer for location.", key));
                    return;
                }

                Location location;

                if (section.isConfigurationSection(key)) {
                    ConfigurationSection locationSection = section.getConfigurationSection(key);

                    String worldName = locationSection.getString("world");
                    String x = locationSection.getString("x");
                    String y = locationSection.getString("y");
                    String z = locationSection.getString("z");
                    String yaw = locationSection.getString("yaw", "0.0");
                    String pitch = locationSection.getString("pitch", "0.0");

                    location = deserializeLocation(String.join(":", worldName, x, y, z, yaw, pitch));
                } else {
                    location = deserializeLocation(section.getString(key));
                }

                if (location == null) return;

                addLocation(Integer.parseInt(key), location, hacker);
            });
        }
    }

    @Override
    public void addLocation(int number, Location location, boolean hacker) {
        ControlLocation controlLocation = locationList.getOrDefault(number, new ControlLocation());

        if (hacker) controlLocation.setHackerLocation(location);
        else controlLocation.setStafferLocation(location);

        locationList.putIfAbsent(number, controlLocation);
    }

    @Override
    public void saveLocations() {
        FileConfiguration config = new YamlConfiguration();
        try {
            config.load(locationFile);
        } catch (IOException | InvalidConfigurationException e) {
            bootstrap.sendException("Error while loading location.yml file: ", e);
            return;
        }

        config.set("hacker", null);
        config.set("staffer", null);

        locationList.forEach((key, location) -> {
            Optional<Location> hackerLocation = location.getHackerLocation();
            Optional<Location> stafferLocation = location.getStafferLocation();

            hackerLocation.ifPresent(hackerLoc -> config.set("hacker." + key, serializeLocation(hackerLoc)));
            stafferLocation.ifPresent(stafferLoc -> config.set("staffer." + key, serializeLocation(stafferLoc)));
        });

        try {
            config.save(locationFile);
        } catch (IOException e) {
            bootstrap.sendException("Error while saving location.yml file: ", e);
        }
    }

    @Override
    public void removeLocation(int key) {
        locationList.remove(key);
    }

    @Override
    public Optional<ControlLocation> getLocationFromKey(int key) {
        return Optional.ofNullable(locationList.get(key));
    }

    @Override
    public Optional<ControlLocation> getFirstLocationFree() {
        Optional<ControlLocation> first = locationList.values()
                .stream()
                .filter(ControlLocation::isFree)
                .findFirst();

        if (!first.isPresent()) first = Optional.ofNullable(locationList.get(1));

        return first;
    }

    @Override
    public Optional<ControlLocation> getPlayerLocation(String playerName) {
        return locationList.values()
                .stream()
                .filter(location -> !location.isFree())
                .filter(location -> location.isPlayerLocation(playerName))
                .findFirst();
    }

    @Override
    public List<Integer> getLocationKeys() {
        return new ArrayList<>(locationList.keySet());
    }

    private boolean isInteger(String input) {
        try {
            Integer.parseInt(input);

            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}
