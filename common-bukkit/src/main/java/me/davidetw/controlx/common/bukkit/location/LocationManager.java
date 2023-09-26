package me.davidetw.controlx.common.bukkit.location;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;

import java.util.List;
import java.util.Optional;

public interface LocationManager {

    default String serializeLocation(Location location) {
        return location.getWorld().getName()
                + ":" + location.getX()
                + ":" + location.getY()
                + ":" + location.getZ()
                + ":" + location.getYaw()
                + ":" + location.getPitch();
    }

    default Location deserializeLocation(String location) {
        String[] data = location.split(":");

        String worldName = data[0];
        double y = Double.parseDouble(data[2]);
        double x = Double.parseDouble(data[1]);
        double z = Double.parseDouble(data[3]);
        float yaw = (data.length > 4) ? Float.parseFloat(data[4]) : 0;
        float pitch = (data.length > 4) ? Float.parseFloat(data[5]) : 0;

        World world = Bukkit.getWorld(worldName);

        if (world == null) {
            // TODO:
        }

        return new Location(world, x, y, z, yaw, pitch);
    }

    void loadLocations();

    void saveLocations();

    void addLocation(int number, Location location, boolean hacker);

    void removeLocation(int key);

    default boolean isLocationKey(int key) {
        return getLocationFromKey(key).isPresent();
    }

    Optional<ControlLocation> getLocationFromKey(int key);

    Optional<ControlLocation> getFirstLocationFree();

    Optional<ControlLocation> getPlayerLocation(String playerName);

    List<Integer> getLocationKeys();
}
