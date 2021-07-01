package me.davidetw.controlx.bungee.utils;

import me.davidetw.controlx.bungee.ControlXBungee;
import me.davidetw.controlx.bungee.file.Language;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Utils {

    public static final Pattern pattern = Pattern.compile("#[a-fA-F0-9]{6}");

    public static String color(String message){
        if (ControlXBungee.isNewVersion()){
            Matcher match = pattern.matcher(message);
            while(match.find()){
                String color = message.substring(match.start(), match.end());
                message = message.replace(color, ChatColor.of(color) + "");
                match = pattern.matcher(message);
            }
        }
        return ChatColor.translateAlternateColorCodes('&',message);
    }

    public static List<String> color(List<String> lore){
        return lore.stream().map(Utils::color).collect(Collectors.toList());
    }

    public static BaseComponent[] colorConsole(String message){
        return TextComponent.fromLegacyText(color(message));
    }

    public static BaseComponent[] colorConsolePrefix(String message){
        return TextComponent.fromLegacyText(color(Language.PREFIX + message));
    }

    public static BaseComponent[] colorConsoleInternal(String message){
        return TextComponent.fromLegacyText(color(Language.PREFIX_INTERNAL + message));
    }

    public static String colorPrefix(String message){
        return color(Language.PREFIX + message);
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
