package me.davidetw.controlx.spigot.manager;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SpigotLocationManager {

    private final Map<Integer, ControlLocation> locationList;

    public SpigotLocationManager() {
        this.locationList = new HashMap<>();
    }

    public Optional<ControlLocation> getFirstLocationFree() {
        return locationList.values()
                .stream()
                .filter(ControlLocation::isFree)
                .filter(ControlLocation::isValid)
                .findFirst();
    }

    public Optional<ControlLocation> getPlayerLocation(String playerName) {
        return locationList.values()
                .stream()
                .filter(location -> !location.isFree())
                .filter(location -> location.isPlayerLocation(playerName))
                .findFirst();
    }

}
