package me.davidetw.controlx.common.bukkit.location;

import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.Objects;
import java.util.Optional;

public final class ControlLocation {

    private Location stafferLocation;
    private Location hackerLocation;

    private boolean free;
    private String stafferName;
    private String hackerName;

    public ControlLocation() {
        this.free = true;
    }

    public boolean isPlayerLocation(String playerName) {
        return Objects.equals(playerName, stafferName) || Objects.equals(playerName, hackerName);
    }

    public boolean isValid() {
        return stafferLocation != null && hackerLocation != null;
    }

    public void teleportPlayers(Player staffer, Player hacker) {
        staffer.teleport(stafferLocation);
        setStaffer(staffer.getName());

        hacker.teleport(hackerLocation);
        setHacker(hacker.getName());

        setFree(false);
    }

    public Optional<Location> getStafferLocation() {
        return Optional.ofNullable(stafferLocation);
    }

    public Optional<Location> getHackerLocation() {
        return Optional.ofNullable(hackerLocation);
    }

    public boolean isFree() {
        return isValid() && free;
    }

    public void setFree(boolean free) {
        this.free = free;

        if (free) {
            setStaffer(null);
            setHacker(null);
        }
    }

    public Optional<String> getStafferName() {
        return Optional.ofNullable(stafferName);
    }

    public void setStaffer(String stafferName) {
        this.stafferName = stafferName;
    }

    public Optional<String> getHackerName() {
        return Optional.ofNullable(hackerName);
    }

    public void setHacker(String hackerName) {
        this.hackerName = hackerName;
    }

    public void setStafferLocation(Location stafferLocation) {
        this.stafferLocation = stafferLocation;
    }

    public void setHackerLocation(Location hackerLocation) {
        this.hackerLocation = hackerLocation;
    }

}
