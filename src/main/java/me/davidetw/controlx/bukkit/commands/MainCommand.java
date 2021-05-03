package me.davidetw.controlx.bukkit.commands;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.file.Language;
import me.davidetw.controlx.bukkit.manager.LocationManager;
import me.davidetw.controlx.bukkit.utils.Utils;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.apache.commons.lang.StringUtils;
import org.bukkit.command.*;
import org.bukkit.entity.Player;

public class MainCommand implements CommandExecutor {

    private final ControlXBukkit instance;
    private final FileManager fileManager;
    private final LocationManager locationManager;

    public MainCommand(ControlXBukkit instance){
        this.instance = instance;
        this.fileManager = instance.getFileManager();
        this.locationManager = instance.getLocationManager();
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
                    message = new TextComponent(Utils.color("  &d/ControlX set hacker <number>"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eSet a location of hackers")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/ControlX set hacker"));
                    p.spigot().sendMessage(message);

                    message = new TextComponent(Utils.color("  &d/ControlX set staffer <number>"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eSet a location of staffer")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/ControlX set staffer"));
                    p.spigot().sendMessage(message);
                }

                if (p.hasPermission("ControlX.Tp")){
                    message = new TextComponent(Utils.color("  &d/ControlX tp hacker <number>"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eTp to a location of hackers")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/ControlX tp hacker"));
                    p.spigot().sendMessage(message);

                    message = new TextComponent(Utils.color("  &d/ControlX tp staffer <number>"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eTp a location of staffers")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/ControlX tp staffer"));
                    p.spigot().sendMessage(message);
                }

                if (p.hasPermission("ControlX.Remove")){
                    message = new TextComponent(Utils.color("  &d/ControlX Remove <number>"));
                    message.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,new ComponentBuilder(Utils.color("&eRemove a location of staffer and hackers")).create()));
                    message.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND,"/ControlX remove hacker"));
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
                sender.sendMessage(Utils.color("  &d/ControlX Set hacker <number> &8- &eSet a location of hackers"));
                sender.sendMessage(Utils.color("  &d/ControlX Set staffer <number> &8- &eSet a location of staffers"));
                sender.sendMessage(Utils.color("  &d/ControlX Tp hacker <number> &8- &eTp to a location of hackers"));
                sender.sendMessage(Utils.color("  &d/ControlX Tp staffer <number> &8- &eTp a location of staffers"));
                sender.sendMessage(Utils.color("  &d/ControlX Remove <number> &8- &eRemove a location of staffers and hackers"));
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
            String arg1 = args[1];

            if (args[0].equalsIgnoreCase("remove")){
                if (checkPerm(sender,"Remove")) {
                    Player p = (Player) sender;

                    String num = args[1];
                    if (!StringUtils.isNumeric(num)){
                        p.sendMessage(Utils.colorPrefix(Language.NOT_NUMBER.replace("%string%",num)));
                        return true;
                    }

                    int i = Integer.parseInt(num);

                    if (!locationManager.containsLocation(i)){
                        p.sendMessage(Utils.colorPrefix(Language.LOCATION_NOT_FOUND.replace("%type%","").replace("%num%",num)));
                        return true;
                    }

                    locationManager.removeLocation(i);
                    sender.sendMessage(Utils.colorPrefix(Language.LOCATION_REMOVE.replace("%num%","" + i)));
                }
                return true;
            }

            if (!checkArg(arg1)) {
                sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
                return true;
            }

            if (args[0].equalsIgnoreCase("set")){

                arg1 = arg1.toLowerCase();

                if (checkPerm(sender,"Set")){
                    Player p = (Player)sender;

                    locationManager.loadLocation(p.getLocation(), arg1.equals("staffer"),1);
                    sender.sendMessage(Utils.colorPrefix(Language.LOCATION_SAVED.replace("%type%",arg1).replace("%num%","" + 1)));
                }

            }else if (args[0].equalsIgnoreCase("tp")){

                if (checkPerm(sender,"Set")){
                    Player p = (Player)sender;

                    if (!locationManager.containsLocation(1)){
                        p.sendMessage(Utils.colorPrefix(Language.LOCATION_NOT_FOUND.replace("%type%",arg1).replace("%num%","" + 1)));
                        return true;
                    }

                    locationManager.teleportPlayerAtLocation(p,1,args[1].equalsIgnoreCase("staffer"));
                    sender.sendMessage(Utils.colorPrefix(Language.LOCATION_TP.replace("%type%",arg1).replace("%num%","" + 1)));
                }
            } else {
                sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
            }
        }else if (args.length == 3){
            String arg1 = args[1];

            if (!checkArg(arg1)) {
                sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
                return true;
            }

            if (args[0].equalsIgnoreCase("set")){

                if (checkPerm(sender,"Set")){
                    Player p = (Player)sender;

                    String num = args[2];
                    if (!StringUtils.isNumeric(num)){
                        p.sendMessage(Utils.colorPrefix(Language.NOT_NUMBER.replace("%string%",num)));
                        return true;
                    }

                    int i = Integer.parseInt(num);

                    if (i == 0){
                        p.sendMessage(Utils.colorPrefix(Language.NOT_NUMBER.replace("%string%",num)));
                        return true;
                    }

                    locationManager.loadLocation(p.getLocation(), arg1.equals("staffer"),i);
                    sender.sendMessage(Utils.colorPrefix(Language.LOCATION_SAVED.replace("%type%",arg1).replace("%num%",num)));
                }

            }else if (args[0].equalsIgnoreCase("tp")) {

                if (checkPerm(sender,"Tp")) {
                    Player p = (Player)sender;

                    String num = args[2];
                    if (!StringUtils.isNumeric(num)){
                        p.sendMessage(Utils.colorPrefix(Language.NOT_NUMBER.replace("%string%",num)));
                        return true;
                    }

                    int i = Integer.parseInt(num);

                    if (!locationManager.containsLocation(i)){
                        p.sendMessage(Utils.colorPrefix(Language.LOCATION_NOT_FOUND.replace("%type%",arg1).replace("%num%",num)));
                        return true;
                    }

                    locationManager.teleportPlayerAtLocation(p,i,args[1].equalsIgnoreCase("staffer"));
                    sender.sendMessage(Utils.colorPrefix(Language.LOCATION_TP.replace("%type%",arg1).replace("%num%","" + i)));
                }
            } else {
                sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
            }
        }else {
            sender.sendMessage(Utils.colorPrefix(Language.COMMAND_NOT_FOUND));
        }

        return true;
    }

    private boolean checkArg(String arg){
        return arg.equalsIgnoreCase("staffer") || arg.equalsIgnoreCase("hacker");
    }

    private boolean checkPerm(CommandSender sender,String type){
        if (!(sender instanceof Player)){
            sender.sendMessage(Utils.colorPrefix(Language.ONLY_PLAYER));
            return false;
        }

        if (!sender.hasPermission("ControlX." + type)){
            sender.sendMessage(Utils.colorPrefix(Language.NO_PERMISSION));
            return false;
        }

        return true;
    }
}
