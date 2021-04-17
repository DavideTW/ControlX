package me.davidetw.controlx.bungee.commands;

import me.davidetw.controlx.bungee.ControlXBungee;
import me.davidetw.controlx.bungee.MySQL;
import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.Utils;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TabComplete{

    public Iterable<String> onTabComplete(CommandSender sender, String[] args) {
        List<String> suggestion = new ArrayList<>();
        if (sender instanceof ProxiedPlayer){
            switch (args.length) {
                case 1:
                    if (sender.hasPermission("BControlX.Reload")) {
                        suggestion.add("reload");
                    }
                    if (sender.hasPermission("BControlX.List")) {
                        suggestion.add("list");
                    }
                    if (Language.CONTROL_STAFFER_COUNT) {
                        if (sender.hasPermission("BControlX.List")) {
                            suggestion.add("top");
                        }
                    }
                    if (Language.SAVE_CONTROL) {
                        if (sender.hasPermission("BControlX.Info")) {
                            suggestion.add("info");
                        }
                    }
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[0].toLowerCase()));
                    break;
                case 2:
                    if (Language.CONTROL_STAFFER_COUNT && args[0].equalsIgnoreCase("top")) {
                        if (sender.hasPermission("BControlX.Top.Get")) {
                            suggestion.add("get");
                        }
                        if (sender.hasPermission("BControlX.Top.Set")) {
                            suggestion.add("set");
                        }
                        if (sender.hasPermission("BControlX.Top.Reset")) {
                            suggestion.add("reset");
                        }
                        if (sender.hasPermission("BControlX.Top.Delete")) {
                            suggestion.add("reset");
                        }
                    }
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
                    break;
            }
        }else{
            switch (args.length){
                case 1:
                    suggestion.add("reload");
                    suggestion.add("list");
                    if (Language.CONTROL_STAFFER_COUNT){
                        suggestion.add("top");
                    }
                    if (Language.SAVE_CONTROL){
                        suggestion.add("info");
                    }
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[0].toLowerCase()));
                    break;
                case 2:
                    if (Language.CONTROL_STAFFER_COUNT && args[0].equalsIgnoreCase("top")){
                        suggestion.add("get");
                        suggestion.add("set");
                        suggestion.add("reset");
                        suggestion.add("delete");
                    }
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
                    break;
            }
        }
        return suggestion;
    }
}
