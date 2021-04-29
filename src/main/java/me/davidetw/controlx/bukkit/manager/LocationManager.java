package me.davidetw.controlx.bukkit.manager;

import me.davidetw.controlx.bukkit.utils.object.ControlLocation;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class LocationManager {

    private final List<ControlLocation> locationList = new ArrayList<>();

    public ControlLocation getLocationPlayer(Player player){
        for(ControlLocation location : getLocationBusy()){
            if (location.getHacker() == player || location.getStaffer() == player){
                return location;
            }
        }

        return null;
    }

    private List<ControlLocation> getLocationBusy(){
        List<ControlLocation> locationBusy = new ArrayList<>();

        for (ControlLocation location : locationList){
            if (!location.isFree()){
                locationBusy.add(location);
            }
        }

        return locationBusy;
    }

    public ControlLocation getFirstFree(){
        for(ControlLocation location : locationList){
            if (location.isFree()){
                return location;
            }
        }

        return locationList.get(0);
    }

    public void teleportPlayerAtLocation(Player p, int i,boolean staffer){
        Location location = (staffer) ? locationList.get(i).getStafferLocation() : locationList.get(i).getHackerLocation();

        if (location != null){
            p.teleport(location);
        }else{
            Bukkit.getLogger().info("Errore. Location "); // TODO
        }
    }

    public void teleportPlayers(Player staffer,Player hacker,ControlLocation location){
        staffer.teleport(location.getStafferLocation());
        location.setStaffer(staffer);
        hacker.teleport(location.getHackerLocation());
        location.setHacker(hacker);

        location.setFree(false);
    }

    public void loadLocation(){
        // TODO
    }

    public void saveLocation(Location location){
        // TODO
    }
}
