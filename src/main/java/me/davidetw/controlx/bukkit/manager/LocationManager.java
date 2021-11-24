package me.davidetw.controlx.bukkit.manager;

import com.google.common.io.ByteStreams;
import me.davidetw.controlx.bukkit.ControlXBukkit;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.utils.Utils;
import me.davidetw.controlx.bukkit.utils.object.ControlLocation;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LocationManager {

    private final ControlXBukkit instance;
    private final FileManager fileManager;
    private final HashMap<Integer,ControlLocation> locationList = new HashMap<>();

    public LocationManager(ControlXBukkit instance) {
        this.instance = instance;
        this.fileManager = instance.getFileManager();
        Bukkit.getScheduler().runTask(instance, this::loadLocations);
    }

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

        for (ControlLocation location : locationList.values()){
            if (!location.isFree()){
                locationBusy.add(location);
            }
        }

        return locationBusy;
    }

    public ControlLocation getFirstFree(){
        for(ControlLocation location : locationList.values()){
            if (location.isFree()){
                return location;
            }
        }

        return locationList.get(1);
    }

    public void teleportPlayerAtLocation(Player p, int i,boolean staffer){
        Location location = (staffer) ? locationList.get(i).getStafferLocation() : locationList.get(i).getHackerLocation();

        if (location != null){
            p.teleport(location);
        }else{
            Bukkit.getConsoleSender().sendMessage(Utils.colorPrefixInternal("&cError while teleporting players to a location... Try to re-set the location or contact support on discord."));
        }
    }

    public void teleportPlayers(Player staffer,Player hacker,ControlLocation location){
        staffer.teleport(location.getStafferLocation());
        location.setStaffer(staffer);
        hacker.teleport(location.getHackerLocation());
        location.setHacker(hacker);

        location.setFree(false);
    }

    public void loadLocations(){
        FileConfiguration locationFileManager = fileManager.getLocationFileManager();

        locationList.clear();
        loadLocationType(locationFileManager,"hacker");
        loadLocationType(locationFileManager,"staffer");
    }

    private void loadLocationType(FileConfiguration locationFileManager, String loc){
        for(String s : locationFileManager.getConfigurationSection(loc).getKeys(false)){
            int i = Integer.parseInt(s);

            World w = Bukkit.getWorld(locationFileManager.getString(loc + "." + s + ".world"));
            double x = locationFileManager.getDouble(loc + "." + s + ".x");
            double y = locationFileManager.getDouble(loc + "." + s + ".y");
            double z = locationFileManager.getDouble(loc + "." + s + ".z");
            double yaw = locationFileManager.getDouble(loc + "." + s + ".yaw");
            double pitch = locationFileManager.getDouble(loc + "." + s + ".pitch");
            Location location = new Location(w,x,y,z,(float)yaw,(float)pitch);
            loadLocation(location, loc.equalsIgnoreCase("staffer"),i);
        }
    }

    public void setLocation(Location location, String type, int i){
        ControlLocation controlLocation = locationList.get(i);

        if (controlLocation == null){
            controlLocation = new ControlLocation();
        }

        if (type.equalsIgnoreCase("hacker")){
            controlLocation.setHackerLocation(location);
        }else{
            controlLocation.setStafferLocation(location);
        }
        locationList.put(i,controlLocation);
    }

    public void saveLocations(){
        FileConfiguration locationFileManager = fileManager.getLocationFileManager();

        if (locationList.size() == 0){
            try {
                try (InputStream is = instance.getResource("bukkit/location.yml");
                     OutputStream os = new FileOutputStream(new File(instance.getDataFolder(), "location.yml"))) {
                    ByteStreams.copy(is, os);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        for(int i : locationList.keySet()){
            ControlLocation controlLocation = locationList.get(i);
            Location stafferLocation = controlLocation.getStafferLocation();
            Location hackerLocation = controlLocation.getHackerLocation();

            if (stafferLocation != null){
                saveLocation(locationFileManager,stafferLocation,"staffer",i);
            }
            if (hackerLocation != null){
                saveLocation(locationFileManager,hackerLocation,"hacker",i);
            }
        }

        fileManager.saveLocation();
    }

    private void saveLocation(FileConfiguration locationFileManager, Location location, String type, int i){
        locationFileManager.set(type + "." + i + ".world",location.getWorld().getName());
        locationFileManager.set(type + "." + i + ".x",location.getX());
        locationFileManager.set(type + "." + i + ".y",location.getY());
        locationFileManager.set(type + "." + i + ".z",location.getZ());
        locationFileManager.set(type + "." + i + ".yaw",location.getYaw());
        locationFileManager.set(type + "." + i + ".pitch",location.getPitch());
    }

    public void loadLocation(Location location, boolean staffer, int number){
        ControlLocation locationStored;
        ControlLocation controlLocation;

        if (!locationList.containsKey(number)){
            controlLocation = (staffer) ? new ControlLocation(location,null) : new ControlLocation(null,location);
        }else{
            locationStored = locationList.get(number);
            controlLocation = locationStored.clone();

            if (staffer){
                controlLocation.setStafferLocation(location);
            }else{
                controlLocation.setHackerLocation(location);
            }

        }

        locationList.put(number,controlLocation);
    }


    public List<String> getIndexPosition(){
        List<String> index = new ArrayList<>();

        for(int i : locationList.keySet()){
            index.add("" + i);
        }

        return index;
    }

    public List<String> getIndexPosition(String type){
        List<String> index = new ArrayList<>();

        for(int i : locationList.keySet()){
            checkType(index,type,i);
        }

        return index;
    }

    private void checkType(List<String> list,String type,int i){

        if (type.equalsIgnoreCase("staffer")){
            if (locationList.get(i).getStafferLocation() != null){
                list.add("" + i);
            }
        }else{
            if (locationList.get(i).getHackerLocation() != null) {
                list.add("" + i);
            }
        }
    }

    public boolean containsLocation(int i){
        return locationList.containsKey(i);
    }

    public boolean containsLocation(int i,String type){
        if (!locationList.containsKey(i)) return false;

        if (type.equalsIgnoreCase("staffer")){
            return locationList.get(i).getStafferLocation() != null;
        }else{
            return locationList.get(i).getHackerLocation() != null;
        }
    }

    public void removeLocation(int i){
        locationList.remove(i);
    }
}
