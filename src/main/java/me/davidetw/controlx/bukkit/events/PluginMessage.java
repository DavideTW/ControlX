package me.davidetw.controlx.bukkit.events;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import me.davidetw.controlx.bukkit.ControlXBukkit;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.file.Language;
import me.davidetw.controlx.bukkit.utils.Utils;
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

    public PluginMessage(FileManager fileManager, ControlXBukkit instance) {
        this.fileManager = fileManager;
        this.instance = instance;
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

        Player p = Bukkit.getPlayerExact(staffer);
        Player q = Bukkit.getPlayerExact(hacker);

        if(channel.equalsIgnoreCase("controlx:control")){

            if (Language.ENABLE_LOCATION){
                World w = Bukkit.getWorld(fileManager.getLocationFileManager().getString("staffer.world"));
                double x = fileManager.getLocationFileManager().getDouble("staffer.x");
                double y = fileManager.getLocationFileManager().getDouble("staffer.y");
                double z = fileManager.getLocationFileManager().getDouble("staffer.z");
                float yaw = (float)fileManager.getLocationFileManager().getDouble("staffer.yaw");
                float pitch = (float)fileManager.getLocationFileManager().getDouble("staffer.pitch");

                Location l = new Location(w,x,y,z,yaw,pitch);
                if (p != null){
                    p.teleport(l);
                }

                w = Bukkit.getWorld(fileManager.getLocationFileManager().getString("hacker.world"));
                x = fileManager.getLocationFileManager().getDouble("hacker.x");
                y = fileManager.getLocationFileManager().getDouble("hacker.y");
                z = fileManager.getLocationFileManager().getDouble("hacker.z");
                yaw = (float)fileManager.getLocationFileManager().getDouble("hacker.yaw");
                pitch = (float)fileManager.getLocationFileManager().getDouble("hacker.pitch");

                l = new Location(w,x,y,z,yaw,pitch);
                if (q != null){
                    q.teleport(l);
                }
            }

            if (Language.GUI_HACKER){
                if (q != null){
                    Utils.createGui(q,"hacker",fileManager);
                    instance.getControlledClick().put(hacker,false);
                }
            }

            if (p != null && q != null){
                instance.getControlled().put(q.getName(),p.getName());
            }

        }else{
            instance.getControlled().remove(q.getName());
            instance.getControlledClick().remove(q.getName());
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
