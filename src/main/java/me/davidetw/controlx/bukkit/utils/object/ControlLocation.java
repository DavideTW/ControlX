package me.davidetw.controlx.bukkit.utils.object;

import org.bukkit.Location;
import org.bukkit.entity.Player;

public class ControlLocation {

    private Location stafferLocation;
    private Location hackerLocation;

    private boolean free;
    private Player staffer;
    private Player hacker;

    public ControlLocation() {
    }

    public ControlLocation(Location stafferLocation, Location hackerLocation) {
        this.stafferLocation = stafferLocation;
        this.hackerLocation = hackerLocation;
        this.free = true;
    }

    public ControlLocation clone(){
        return new ControlLocation(this.stafferLocation,this.hackerLocation);
    }

    public Location getStafferLocation() { return stafferLocation; }

    public Location getHackerLocation() { return hackerLocation; }

    public boolean isFree() { return free; }

    public void setFree(boolean free) { this.free = free; }

    public Player getStaffer() { return staffer; }

    public void setStaffer(Player staffer) { this.staffer = staffer; }

    public Player getHacker() { return hacker; }

    public void setHacker(Player hacker) { this.hacker = hacker; }

    public void setStafferLocation(Location stafferLocation) { this.stafferLocation = stafferLocation; }

    public void setHackerLocation(Location hackerLocation) { this.hackerLocation = hackerLocation; }
}
