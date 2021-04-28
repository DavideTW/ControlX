package me.davidetw.controlx.bukkit.commands;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.file.Language;
import me.davidetw.controlx.bukkit.utils.Utils;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.command.*;
import org.bukkit.entity.Player;

public class MainCommand implements CommandExecutor {

    private final ControlXBukkit instance;
    private final FileManager fileManager;

    public MainCommand(ControlXBukkit instance){
        this.instance = instance;
        this.fileManager = instance.getFileManager();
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
                message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eShow this menu")).create()));
                p.spigot().sendMessage(message);

                if (p.hasPermission("ControlX.Reload")){
                    message = new TextComponent(Utils.color("  &d/ControlX reload"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eReload the plugin")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/ControlX reload"));
                    p.spigot().sendMessage(message);
                }

                if (p.hasPermission("ControlX.Set")){
                    message = new TextComponent(Utils.color("  &d/ControlX set hacker"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eSet the location of the hacker")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/ControlX set hacker"));
                    p.spigot().sendMessage(message);

                    message = new TextComponent(Utils.color("  &d/ControlX set staffer"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eSet the location of the staffer")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/ControlX set staffer"));
                    p.spigot().sendMessage(message);
                }

                p.sendMessage(Utils.color(""));
                p.sendMessage(Utils.color("  &f&kI&r &aDeveloped by &cDavideTW &f&kI&r"));
                p.sendMessage(Utils.color(""));
            }else{
                sender.sendMessage(Utils.color(""));
                sender.sendMessage(Utils.color("  &eControlX&bBukkit  "));
                sender.sendMessage(Utils.color(""));
                sender.sendMessage(Utils.color("  &d/ControlX &8- &eShow this menu"));
                sender.sendMessage(Utils.color("  &d/ControlX Reload &8- &eReload the plugin"));
                sender.sendMessage(Utils.color("  &d/ControlX Set hacker &8- &eSet the location of the hacker"));
                sender.sendMessage(Utils.color("  &d/ControlX Set staffer &8- &eSet the location of the staffer"));
                sender.sendMessage(Utils.color(""));
                sender.sendMessage(Utils.color(" &aDeveloped by &cDavideTW "));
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

                setLocation(args[1].toLowerCase(),p);
                sender.sendMessage(Utils.colorPrefix(Language.LOCATION_SAVED.replace("%type%",args[1].toLowerCase())));
            }else {
                sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
            }
        }else {
            sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
        }

        return true;
    }

    private void setLocation(String type,Player p){
        fileManager.getLocationFileManager().set(type + ".world",p.getLocation().getWorld().getName());
        fileManager.getLocationFileManager().set(type + ".x",p.getLocation().getX());
        fileManager.getLocationFileManager().set(type + ".y",p.getLocation().getY());
        fileManager.getLocationFileManager().set(type + ".z",p.getLocation().getZ());
        fileManager.getLocationFileManager().set(type + ".yaw",p.getLocation().getYaw());
        fileManager.getLocationFileManager().set(type + ".pitch",p.getLocation().getPitch());
        fileManager.saveLocation();
    }
}
