package me.davidetw.controlx.bukkit.commands;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import me.davidetw.controlx.bukkit.manager.LocationManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class TabComplete implements TabCompleter {

    private LocationManager locationManager;

    public TabComplete(ControlXBukkit instance) {
        this.locationManager = instance.getLocationManager();
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String label, String[] args) {
        if (cmd.getName().equalsIgnoreCase("ControlX")){
            List<String> suggestion = new ArrayList<>();
            if (args.length == 1){
                if (sender.hasPermission("ControlX.Reload")){
                    suggestion.add("reload");
                }
                if (sender.hasPermission("ControlX.Set")){
                    suggestion.add("set");
                }
                if (sender.hasPermission("ControlX.Tp")){
                    suggestion.add("tp");
                }
                if (sender.hasPermission("ControlX.Remove")){
                    suggestion.add("remove");
                }
                suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[0].toLowerCase()));
            }else if (args.length == 2 && args[0].equalsIgnoreCase("set")){
                if (sender.hasPermission("ControlX.Set")){
                    suggestion.add("staffer");
                    suggestion.add("hacker");
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
                }
            }else if (args.length == 2 && args[0].equalsIgnoreCase("tp")){
                if (sender.hasPermission("ControlX.Tp")){
                    suggestion.add("staffer");
                    suggestion.add("hacker");
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
                }
            }else if (args.length == 2 && args[0].equalsIgnoreCase("remove")){
                if (sender.hasPermission("ControlX.Remove")){
                    suggestion.addAll(locationManager.getIndexPosition());
                }
            }else if(args.length == 3 && args[0].equalsIgnoreCase("tp") && (args[1].equalsIgnoreCase("staffer") || args[1].equalsIgnoreCase("hacker"))){
                if (sender.hasPermission("ControlX.Tp")){
                    suggestion.addAll(locationManager.getIndexPosition(args[1]));
                }
            }
            return suggestion;
        }
        return null;
    }
}
