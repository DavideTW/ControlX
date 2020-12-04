package me.davidetw.controlx.bungee.utils;

import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;

public class Utils {

    public static String color(String message){
        return ChatColor.translateAlternateColorCodes('&',message);
    }

    public static BaseComponent[] colorConsole(String message){
        return TextComponent.fromLegacyText(ChatColor.translateAlternateColorCodes('&',message));
    }

    public static BaseComponent[] colorConsolePrefix(String message){
        return TextComponent.fromLegacyText(ChatColor.translateAlternateColorCodes('&', Language.PREFIX + message));
    }

    public static String colorPrefix(String message){
        return ChatColor.translateAlternateColorCodes('&',Language.PREFIX + message);
    }
}
