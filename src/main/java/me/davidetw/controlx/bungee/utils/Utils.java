package me.davidetw.controlx.bungee.utils;

import me.davidetw.controlx.bungee.file.Language;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class Utils {

    public static String color(String message){
        return ChatColor.translateAlternateColorCodes('&',message);
    }

    public static List<String> color(List<String> lore){
        return lore.stream().map(Utils::color).collect(Collectors.toList());
    }

    public static BaseComponent[] colorConsole(String message){
        return TextComponent.fromLegacyText(ChatColor.translateAlternateColorCodes('&',message));
    }

    public static BaseComponent[] colorConsolePrefix(String message){
        return TextComponent.fromLegacyText(ChatColor.translateAlternateColorCodes('&', Language.PREFIX + message));
    }

    public static BaseComponent[] colorConsoleInternal(String message){
        return TextComponent.fromLegacyText(ChatColor.translateAlternateColorCodes('&', Language.PREFIX_INTERNAL + message));
    }

    public static String colorPrefix(String message){
        return ChatColor.translateAlternateColorCodes('&',Language.PREFIX + message);
    }

    public static boolean isNumber(String s){
        try {
            Integer.parseInt(s);
        }catch(NumberFormatException e) {
            return false;
        }
        return true;
    }

    public static void sendToBukkit(String channel, String message, ServerInfo server) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(stream);
        try {
            out.writeUTF(message);
        } catch (IOException ignored) {
        }
        server.sendData(channel, stream.toByteArray());
    }
}
