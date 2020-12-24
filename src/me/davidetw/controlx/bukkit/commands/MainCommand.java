package me.davidetw.controlx.bukkit.commands;

import me.davidetw.controlx.bukkit.file.Language;
import me.davidetw.controlx.bukkit.utils.Utils;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class MainCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!cmd.getName().equalsIgnoreCase("controlx")){
            return true;
        }

        if (!(sender instanceof Player)){
            sender.sendMessage(Utils.colorPrefix(Language.ONLY_PLAYER));
            return true;
        }

        if (args.length != 2){
            sender.sendMessage(Utils.colorPrefix(Language.USAGE));
            return true;
        }

        if (!args[0].equalsIgnoreCase("set")){
            sender.sendMessage(Utils.colorPrefix(Language.USAGE));
            return true;
        }

        if (!args[1].equalsIgnoreCase("hacker") && !args[1].equalsIgnoreCase("staffer")){
            sender.sendMessage(Utils.colorPrefix(Language.USAGE));
            return true;
        }


        return true;
    }
}
