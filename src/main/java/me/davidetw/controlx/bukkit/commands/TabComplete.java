package me.davidetw.controlx.bukkit.commands;

import me.davidetw.controlx.bukkit.file.Language;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class TabComplete implements TabCompleter {

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String label, String[] args) {
        if (cmd.getName().equalsIgnoreCase("ControlX")){
            List<String> suggestion = new ArrayList<>();
            if (sender instanceof Player){
                if (args.length == 1){
                    if (sender.hasPermission("ControlX.Reload")){
                        suggestion.add("reload");
                    }
                    if (Language.ENABLE_LOCATION){
                        if (sender.hasPermission("ControlX.Set")){
                            suggestion.add("set");
                        }
                    }
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[0].toLowerCase()));
                }else if (args.length == 2 && args[0].equalsIgnoreCase("set")){
                    if (Language.ENABLE_LOCATION){
                        if (sender.hasPermission("ControlX.Set")){
                            suggestion.add("staffer");
                            suggestion.add("hacker");
                            suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
                        }
                    }
                }
                return suggestion;
            }else{
                if (args.length == 1){
                    suggestion.add("reload");
                    if (Language.ENABLE_LOCATION){
                        suggestion.add("set");
                    }
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[0].toLowerCase()));
                }else if (args.length == 2 && args[0].equalsIgnoreCase("set")){
                    if (Language.ENABLE_LOCATION) {
                        suggestion.add("staffer");
                        suggestion.add("hacker");
                        suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
                    }
                }
            }
            return suggestion;
        }
        return null;
    }
}
