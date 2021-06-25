package me.davidetw.controlx.bukkit.file;

import org.bukkit.configuration.file.FileConfiguration;

public class Language {
    /**
     * Messaggi
     */

    public static String PREFIX = "&eControlX &7» ";
    public static String PREFIX_INTERNAL = "&eControlX&bBukkit&8 &7» ";

    public static String ONLY_PLAYER = "&cSolo i player possono eseguire questo comando.";
    public static String NO_PERMISSION = "&cNon hai il permesso per eseguire questo comando.";
    public static String COMMAND_NOT_FOUND = "&cComando non trovato. &aUtilizza &a/ControlX&a per vedere tutti i comandi disponibili.";
    public static String NOT_NUMBER = "&cLa stringa %string% non risulta un numbero valido.";
    public static String LOCATION_NOT_FOUND = "&cLa location %num% &a%type% non e' stata trovata!.";

    public static String RELOAD = "&aPlugin ricaricato correttamente!";

    public static String LOCATION_SAVED = "&ePosizione numero %num% &a%type%&e salvata!";
    public static String LOCATION_TP = "&eTeletrasportato alla posizione %num% &a%type%!";
    public static String LOCATION_REMOVE = "&ePosizione numero %num%&c rimossa!";

    /**
     * Config
     */

    public static boolean ENABLE_MOVE = false;
    public static boolean ENABLE_DROP = true;
    public static boolean ENABLE_BREAK = true;
    public static boolean ENABLE_PLACE = true;
    public static boolean ENABLE_DAMAGE_BY_ENTITY = true;
    public static boolean ENABLE_DAMAGE = true;

    public static boolean ENABLE_CHAT = true;
    public static boolean ENABLE_UNIQUE_CHAT = true;
    public static String CHAT_FORMAT = "%name% &7» %message%";
    public static boolean CHAT_LOGGER = true;
    public static boolean CHAT_HIDE_NICK = true;
    public static String CHAT_STAFFER_PREFIX = "&eStaffer";
    public static String CHAT_HACKER_PREFIX = "&cHacker";

    public static boolean GUI_HACKER = true;

    public static int TASK_DELAY = 5;

    public static void loadMessages(FileConfiguration messages){
        PREFIX = messages.getString("prefix");

        ONLY_PLAYER = messages.getString("error.only-player");
        NO_PERMISSION = messages.getString("error.no-permission");
        COMMAND_NOT_FOUND = messages.getString("error.command-not-found");
        NOT_NUMBER = messages.getString("error.not-a-number");
        LOCATION_NOT_FOUND = messages.getString("error.location-not-found");

        LOCATION_SAVED = messages.getString("location.saved");
        LOCATION_TP = messages.getString("location.teleport");
        LOCATION_REMOVE = messages.getString("location.remove");

        RELOAD = messages.getString("message.reload");
    }

    public static void loadConfig(FileConfiguration config){
        ENABLE_MOVE = config.getBoolean("enable.playerMoveEvent");
        ENABLE_DROP = config.getBoolean("enable.playerDropItemEvent");
        ENABLE_BREAK = config.getBoolean("enable.blockBreakEvent");
        ENABLE_PLACE = config.getBoolean("enable.blockPlaceEvent");
        ENABLE_DAMAGE_BY_ENTITY = config.getBoolean("enable.entityDamageByEntityEvent");
        ENABLE_DAMAGE = config.getBoolean("enable.entityDamage");
        ENABLE_CHAT = config.getBoolean("chat.enable");
        ENABLE_UNIQUE_CHAT = config.getBoolean("chat.enable-unique");
        CHAT_FORMAT = config.getString("chat.format");
        GUI_HACKER = config.getBoolean("gui.hacker");
        CHAT_LOGGER = config.getBoolean("chat.logger");
        CHAT_HIDE_NICK = config.getBoolean("chat.hide-nick.enable");
        CHAT_STAFFER_PREFIX = config.getString("chat.hide-nick.staffer-prefix");
        CHAT_HACKER_PREFIX = config.getString("chat.hide-nick.hacker-prefix");
        TASK_DELAY = config.getInt("task-delay");
    }
}
