package me.davidetw.controlx.bukkit.file;

import org.bukkit.configuration.file.FileConfiguration;

public class Language {

    public static String PREFIX = "&eControlX &7» ";

    public static String ONLY_PLAYER = "&cSolo i player possono eseguire questo comando.";
    public static String USAGE = "&cUsa &e/ControlX set staffer/hacker.";

    public static void loadMessages(FileConfiguration messages){
        PREFIX = messages.getString("prefix");
        ONLY_PLAYER = messages.getString("error.only-player");
        USAGE = messages.getString("error.usage");
    }
}
