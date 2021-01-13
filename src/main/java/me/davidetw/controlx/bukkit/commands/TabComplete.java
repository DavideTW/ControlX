package me.davidetw.controlx.bukkit.commands;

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
                sender.sendMessage("Called TabComplete ControlX player args: " + args.length);
                if (args.length == 1){
                    if (sender.hasPermission("ControlX.Reload")){
                        suggestion.add("reload");
                        sender.sendMessage("Added reload");
                    }
                    if (sender.hasPermission("ControlX.Set")){
                        suggestion.add("set");
                        sender.sendMessage("Added set");
                    }
                }else if (args.length == 2 && args[1].equalsIgnoreCase("set")){
                    if (sender.hasPermission("ControlX.Set")){
                        suggestion.add("staffer");
                        suggestion.add("hacker");
                        suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
                        sender.sendMessage("Added set staffer");
                        sender.sendMessage("Added set hacker");
                    }
                }
                return suggestion;
            }else{
                if (args.length == 1){
                    suggestion.add("reload");
                    suggestion.add("set");
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[0].toLowerCase()));
                }else if (args.length == 2 && args[1].equalsIgnoreCase("set")){
                    suggestion.add("staffer");
                    suggestion.add("hacker");
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
                }
            }
            return suggestion;
        }
        return null;
    }
}
