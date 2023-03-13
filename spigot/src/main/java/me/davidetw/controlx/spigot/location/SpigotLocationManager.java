package me.davidetw.controlx.spigot.location;

import me.davidetw.controlx.common.platform.bukkit.location.LocationManager;
import me.davidetw.controlx.common.platform.bukkit.location.ControlLocation;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public final class SpigotLocationManager implements LocationManager {

    private final Map<Integer, ControlLocation> locationList;

    public SpigotLocationManager() {
        this.locationList = new HashMap<>();
    }

    @Override
    public Optional<ControlLocation> getFirstLocationFree() {
        return locationList.values()
                .stream()
                .filter(ControlLocation::isFree)
                .filter(ControlLocation::isValid)
                .findFirst();
    }

    @Override
    public Optional<ControlLocation> getPlayerLocation(String playerName) {
        return locationList.values()
                .stream()
                .filter(location -> !location.isFree())
                .filter(location -> location.isPlayerLocation(playerName))
                .findFirst();
    }

}
