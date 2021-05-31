package me.davidetw.controlx.velocity.utils;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import com.velocitypowered.api.proxy.messages.ChannelMessageSink;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import me.davidetw.controlx.velocity.file.Language;
import net.kyori.adventure.text.Component;

import java.util.List;
import java.util.stream.Collectors;

public class Utils {

    public static String color(String message){
        return message.replaceAll("&","§");
    }

    public static List<String> color(List<String> lore){
        return lore.stream().map(Utils::color).collect(Collectors.toList());
    }

    public static String colorPrefixInternal(String message){
        return color(Language.PREFIX_INTERNAL + message);
    }

    public static Component colorConsole(String message){
        return Component.text(color(message));
    }

    public static Component colorPrefix(String message){
        return Component.text(color(Language.PREFIX + message));
    }

    public static String colorPrefixConsole(String message){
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

    public static void sendToBukkit(String channel,ChannelMessageSink receiver, String message) {
        ByteArrayDataOutput buf = ByteStreams.newDataOutput();
        buf.writeUTF(message);
        receiver.sendPluginMessage(MinecraftChannelIdentifier.from(channel), buf.toByteArray());
    }
}
