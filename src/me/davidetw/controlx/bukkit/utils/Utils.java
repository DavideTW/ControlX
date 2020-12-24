package me.davidetw.controlx.bukkit.utils;

import me.davidetw.controlx.bukkit.file.Language;
import org.bukkit.ChatColor;

public class Utils {

    public static String color(String s){
        return ChatColor.translateAlternateColorCodes('&',s);
    }

    public static String colorPrefix(String s){
        return ChatColor.translateAlternateColorCodes('&', Language.PREFIX + s);
    }
}
