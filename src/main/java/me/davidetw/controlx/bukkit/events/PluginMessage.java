package me.davidetw.controlx.bukkit.events;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import me.davidetw.controlx.bukkit.ControlXBukkit;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.file.Language;
import me.davidetw.controlx.bukkit.manager.LocationManager;
import me.davidetw.controlx.bukkit.utils.Utils;
import me.davidetw.controlx.bukkit.utils.object.ControlLocation;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class PluginMessage implements PluginMessageListener {

    private final FileManager fileManager;
    private final ControlXBukkit instance;
    private final LocationManager locationManager;

    public PluginMessage(ControlXBukkit instance) {
        this.instance = instance;
        this.fileManager = instance.getFileManager();
        this.locationManager = instance.getLocationManager();
    }

    @Override
    public void onPluginMessageReceived(String channel, Player player, byte[] bytes) {
        if (!channel.equalsIgnoreCase("controlx:control") && !channel.equalsIgnoreCase("controlx:finish")){
            return;
        }

        ByteArrayDataInput in = ByteStreams.newDataInput(bytes);
        String[] message = in.readUTF().split(":");
        String staffer = message[0];
        String hacker = message[1];

        if (channel.equalsIgnoreCase("controlx:control")){
            Bukkit.getScheduler().runTaskLater(instance, () -> {

                Player p = Bukkit.getPlayerExact(staffer);
                Player q = Bukkit.getPlayerExact(hacker);

                if (p == null || q == null){
                    Bukkit.getConsoleSender().sendMessage(Utils.colorPrefixInternal("&cError while finding a player from the control... is the two players allowed to connect to server?"));
                    return;
                }

                ControlLocation firstFree = locationManager.getFirstFree();

                if (firstFree != null && firstFree.getHackerLocation() != null && firstFree.getStafferLocation() != null) {
                    locationManager.teleportPlayers(p,q,firstFree);
                }else{
                    Bukkit.getConsoleSender().sendMessage(Utils.colorPrefixInternal("&cError while teleporting players... is the location set?"));
                }

                if (Language.GUI_HACKER){
                    Utils.createGui(q,"hacker",fileManager);
                    instance.getControlledClick().put(hacker,false);
                }

                instance.getControlled().put(q.getName(),p.getName());
            },Language.TASK_DELAY);
        }else{
            Player p = Bukkit.getPlayerExact(staffer);

            ControlLocation locationPlayer = locationManager.getLocationPlayer(p);

            if (locationPlayer != null){
                locationPlayer.setFree(true);
            }

            instance.getControlled().remove(hacker);
            instance.getControlledClick().remove(hacker);
        }

    }

    public void sendBungeecord(Player p, String subChannel, String message) {
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(b);
        try{
            out.writeUTF(subChannel);
            out.writeUTF(message);
        }catch (IOException ex) {
        }
        p.sendPluginMessage(instance, "controlx:command", b.toByteArray());
    }

}
