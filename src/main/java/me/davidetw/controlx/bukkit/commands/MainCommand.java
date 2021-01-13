package me.davidetw.controlx.bukkit.commands;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.file.Language;
import me.davidetw.controlx.bukkit.utils.Utils;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainCommand implements TabExecutor {

    private final ControlXBukkit instance;
    private final FileManager fileManager;

    public MainCommand(ControlXBukkit instance, FileManager fileManager){
        this.instance = instance;
        this.fileManager = fileManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!cmd.getName().equalsIgnoreCase("controlx")){
            return true;
        }

        if (args.length == 0){
            if (sender instanceof Player){

                Player p = (Player)sender;

                if (!p.hasPermission("ControlX.Help")){
                    sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
                    return true;
                }

                p.sendMessage(Utils.color(""));
                p.sendMessage(Utils.color("  &eControlX&bBukkit  "));
                p.sendMessage(Utils.color(""));

                TextComponent message = new TextComponent(Utils.color("  &d/ControlX"));
                message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eMostra questo menu")).create()));
                p.spigot().sendMessage(message);

                if (p.hasPermission("ControlX.Reload")){
                    message = new TextComponent(Utils.color("  &d/ControlX reload"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eRicarica il plugin")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/ControlX reload"));
                    p.spigot().sendMessage(message);
                }

                if (Language.ENABLE_LOCATION){
                    if (p.hasPermission("ControlX.Set")){
                        message = new TextComponent(Utils.color("  &d/ControlX set hacker"));
                        message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eImposta la posizione dell'hacker")).create()));
                        message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/ControlX set hacker"));
                        p.spigot().sendMessage(message);

                        message = new TextComponent(Utils.color("  &d/ControlX set staffer"));
                        message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eImposta la posizione dello staffer")).create()));
                        message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/ControlX set staffer"));
                        p.spigot().sendMessage(message);
                    }
                }

                p.sendMessage(Utils.color(""));
                p.sendMessage(Utils.color("  &aDeveloped by &cDavideTW"));
                p.sendMessage(Utils.color(""));
            }else{
                sender.sendMessage(Utils.color(""));
                sender.sendMessage(Utils.color("  &eControlX&bBukkit  "));
                sender.sendMessage(Utils.color(""));
                sender.sendMessage(Utils.color("  &d/ControlX &8- &eMostra questo menu"));
                sender.sendMessage(Utils.color("  &d/ControlX Reload &8- &eRicarica il plugin"));
                if (Language.ENABLE_LOCATION){
                    sender.sendMessage(Utils.color("  &d/ControlX Set hacker &8- &eImposta la posizione dell'hacker"));
                    sender.sendMessage(Utils.color("  &d/ControlX Set staffer &8- &eImposta la posizione dello staffer"));
                }
                sender.sendMessage(Utils.color(""));
                sender.sendMessage(Utils.color("  &f&kI&r &aDeveloped by &cDavideTW &f&kI&r"));
                sender.sendMessage(Utils.color(""));
            }
        }else if (args.length == 1 && args[0].equalsIgnoreCase("reload")){

            if (!sender.hasPermission("ControlX.reload")){
                sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
                return true;
            }

            instance.reloadConfig();
            fileManager.loadFile();

            sender.sendMessage(Utils.colorPrefix(Language.RELOAD));
        }else if (args.length == 2){
            if (args[0].equalsIgnoreCase("set") && (args[1].equalsIgnoreCase("staffer") || args[1].equalsIgnoreCase("hacker"))){

                if (!(sender instanceof Player)){
                    sender.sendMessage(Utils.colorPrefix(Language.ONLY_PLAYER));
                    return true;
                }

                Player p = (Player)sender;

                if (!p.hasPermission("ControlX.Set")){
                    sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
                    return true;
                }

                if (args[1].equals("staffer")) {
                    fileManager.getLocationFileManager().set("staffer.world",p.getLocation().getWorld().getName());
                    fileManager.getLocationFileManager().set("staffer.x",p.getLocation().getX());
                    fileManager.getLocationFileManager().set("staffer.y",p.getLocation().getY());
                    fileManager.getLocationFileManager().set("staffer.z",p.getLocation().getZ());
                    fileManager.getLocationFileManager().set("staffer.yaw",p.getLocation().getYaw());
                    fileManager.getLocationFileManager().set("staffer.pitch",p.getLocation().getPitch());
                    fileManager.saveLocation();

                    sender.sendMessage(Utils.colorPrefix(Language.LOCATION_STAFFER_SAVED));
                }else{
                    fileManager.getLocationFileManager().set("hacker.world",p.getLocation().getWorld().getName());
                    fileManager.getLocationFileManager().set("hacker.x",p.getLocation().getX());
                    fileManager.getLocationFileManager().set("hacker.y",p.getLocation().getY());
                    fileManager.getLocationFileManager().set("hacker.z",p.getLocation().getZ());
                    fileManager.getLocationFileManager().set("hacker.yaw",p.getLocation().getYaw());
                    fileManager.getLocationFileManager().set("hacker.pitch",p.getLocation().getPitch());
                    fileManager.saveLocation();

                    sender.sendMessage(Utils.colorPrefix(Language.LOCATION_HACKER_SAVED));
                }
            }else {
                sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
            }
        }else {
            sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command cmd, String label, String[] args) {
        instance.getLogger().info("TabComplete sender: " + sender);
        instance.getLogger().info("TabComplete cmd: " + cmd);
        instance.getLogger().info("TabComplete args: " + Arrays.toString(args));
        if (cmd.getName().equalsIgnoreCase("ControlX")){
            List<String> suggestion = new ArrayList<>();
            if (sender instanceof ConsoleCommandSender){
                if (args.length == 1){
                    suggestion.add("reload");
                    suggestion.add("set");
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[0].toLowerCase()));
                }else if (args.length == 2 && args[1].equalsIgnoreCase("set")){
                    suggestion.add("staffer");
                    suggestion.add("hacker");
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
                }
                return suggestion;
            }else{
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
            }
            return suggestion;
        }
        return null;
    }
}
