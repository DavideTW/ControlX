package me.davidetw.controlx.bungee.utils;

import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.config.Configuration;

public class Language {

    /**
     * Messaggi
     */

    public static String PREFIX = "&eControlX&bBungee&8 &7» ";

    public static String ONLY_PLAYER = "&cSolo i player possono eseguire questo comando.";
    public static String NO_PERMISSION = "&cNon hai il permesso di eseguire questo comando.";
    public static String CANNOT_CONTROL_YOURSELF = "&cNon puoi controllare te stesso!";
    public static String NOT_IN_CONTROL  = "&cNon puoi useguire comandi in controllo!";
    public static String ONLY_ONE_CONTROL = "&cSei gia' in un controllo con %4%hacker%,&efinisci quel controllo con &a/Finish %hacker%";

    public static String CONTROL_USAGE = "&eUsa: &d/control <nomePlayer>&e.";
    public static String FINISH_USAGE = "&eUsa &d/finish <nomePlayer>&e.";

    public static String ISNT_LOGGED = "&eIl player &c%hacker%&e non e' loggato!";
    public static String PLAYER_NOT_FOUND = "&eIl player &c%hacker%&e non esiste o non e' online!";
    public static String PLAYER_EXEMPT = "&eNon puoi controllare il player &c%hacker%.";
    public static String PLAYER_ALREADY_IN_CONTROL = "&eIl player &c%hacker%&e risulta gia' in controllo.";
    public static String NON_IN_CONTROL = "%hacker% non risulta in controllo.";
    public static String PLAYER_SLOGGED = "&eControllo finito, &c%hacker%&e ha sloggato dal network!";

    public static String CONTROLLING = "&e%staff%&c sta controllando &4%hacker%.";
    public static String FINISHING = "&e%staff%&c ha finito di controllare &4%hacker%.";
    public static String FINISHINGHACKER = "&aControllo terminato. Grazie della pazienza!";
    public static String RELOAD = "&aPlugin ricaricato correttamente!";

    public static String SERVER_NOT_SET = "&eIl server dei controlli non risulta settato. &eUsa &d/ControlX set &eper settarlo.";
    public static String SERVER_OFFLINE = "&cIl server dei &econtrolli&c risulta &4offline&e.";
    public static String SERVER_SET = "&eHai impostato &a&n%server%&r&e come server dei controlli.";
    public static String SERVER_ALREADY = "&a&n%server%&r&e e' gia' settato come server dei controlli.";

    /**
     * Config
     */

    public static String SERVER = "DEFAULT";

    public static Boolean TITLE_ENABLED = true;
    public static Boolean SUBTITLE_ENABLED = true;

    public static String TITLE = "&4Controllo Hack!";
    public static int TITLE_STAY = 100;
    public static int TITLE_FADE_IN = 10;
    public static int TITLE_FADE_OUT = 10;

    public static String SUBTITLE = "&cNon sloggare!";
    public static int SUBTITLE_STAY = 100;
    public static int SUBTITLE_FADE_IN = 10;
    public static int SUBTITLE_FADE_OUT = 10;

    public static Boolean RETURN_STAFFER = true;
    public static Boolean RETURN_HACKER = true;

    public static Boolean CONTROL_STAFFER_COUNT = true;

    public static void createMessages(Configuration config) {
        addDefault(config, "prefix", PREFIX);

        addDefault(config, "error.only_player", ONLY_PLAYER);
        addDefault(config, "error.no_permission", NO_PERMISSION);
        addDefault(config, "error.cannot_control_yourself", CANNOT_CONTROL_YOURSELF);
        addDefault(config, "error.not_in_control", NOT_IN_CONTROL);
        addDefault(config, "error.only_one_control", ONLY_ONE_CONTROL);

        addDefault(config, "usage.control", CONTROL_USAGE);
        addDefault(config, "usage.finish", FINISH_USAGE);

        addDefault(config, "player.isnt_logged", ISNT_LOGGED);
        addDefault(config, "player.not_found", PLAYER_NOT_FOUND);
        addDefault(config, "player.exempt", PLAYER_EXEMPT);
        addDefault(config, "player.already_in_control", PLAYER_ALREADY_IN_CONTROL);
        addDefault(config, "player.non_in_control", NON_IN_CONTROL);
        addDefault(config, "player.slogged", PLAYER_SLOGGED);

        addDefault(config, "message.control", CONTROLLING);
        addDefault(config, "message.finish", FINISHING);
        addDefault(config, "message.reload", RELOAD);
        addDefault(config, "message.finish-hacker", FINISHINGHACKER);

        addDefault(config, "server.not_set", SERVER_NOT_SET);
        addDefault(config, "server.offline", SERVER_OFFLINE);
        addDefault(config, "server.set", SERVER_SET);
        addDefault(config, "server.already", SERVER_ALREADY);
    }

    public static void createConfig(Configuration config) {
        addDefault(config, "controlServer", SERVER);
        addDefault(config, "title.enabled", TITLE_ENABLED);
        addDefault(config, "title.title", TITLE);
        addDefault(config, "title.stay", TITLE_STAY);
        addDefault(config, "title.fadein", TITLE_FADE_IN);
        addDefault(config, "title.fadeout", TITLE_FADE_OUT);
        addDefault(config, "subtitle.enabled", SUBTITLE_ENABLED);
        addDefault(config, "subtitle.subtitle", SUBTITLE);
        addDefault(config, "subtitle.stay", SUBTITLE_STAY);
        addDefault(config, "subtitle.fadein", SUBTITLE_FADE_IN);
        addDefault(config, "subtitle.fadeout", SUBTITLE_FADE_OUT);
        addDefault(config, "return.staffer", RETURN_STAFFER);
        addDefault(config, "return.hacker", RETURN_HACKER);
        addDefault(config, "control-staffer-count-enable", CONTROL_STAFFER_COUNT);
    }

    public static void loadMessages(Configuration config) {
        PREFIX = ChatColor.translateAlternateColorCodes('&', config.getString("prefix"));

        ONLY_PLAYER = ChatColor.translateAlternateColorCodes('&', config.getString("error.only_player"));
        NO_PERMISSION = ChatColor.translateAlternateColorCodes('&', config.getString("error.no_permission"));
        CANNOT_CONTROL_YOURSELF = ChatColor.translateAlternateColorCodes('&', config.getString("error.cannot_control_yourself"));
        NOT_IN_CONTROL = ChatColor.translateAlternateColorCodes('&', config.getString("error.not_in_control"));
        ONLY_ONE_CONTROL = ChatColor.translateAlternateColorCodes('&', config.getString("error.only_one_control"));

        CONTROL_USAGE = ChatColor.translateAlternateColorCodes('&', config.getString("usage.control"));
        FINISH_USAGE = ChatColor.translateAlternateColorCodes('&',config.getString("usage.finish"));

        ISNT_LOGGED = ChatColor.translateAlternateColorCodes('&', config.getString("player.isnt_logged"));
        PLAYER_NOT_FOUND = ChatColor.translateAlternateColorCodes('&', config.getString("player.not_found"));
        PLAYER_EXEMPT = ChatColor.translateAlternateColorCodes('&', config.getString("player.exempt"));
        PLAYER_ALREADY_IN_CONTROL = ChatColor.translateAlternateColorCodes('&', config.getString("player.already_in_control"));
        NON_IN_CONTROL = ChatColor.translateAlternateColorCodes('&',config.getString("player.non_in_control"));
        PLAYER_SLOGGED = ChatColor.translateAlternateColorCodes('&',config.getString("player.slogged"));

        CONTROLLING = ChatColor.translateAlternateColorCodes('&', config.getString("message.control"));
        FINISHING = ChatColor.translateAlternateColorCodes('&',config.getString("message.finish"));
        RELOAD = ChatColor.translateAlternateColorCodes('&',config.getString("message.reload"));
        FINISHINGHACKER  = ChatColor.translateAlternateColorCodes('&',config.getString("message.finish-hacker"));

        SERVER_NOT_SET = ChatColor.translateAlternateColorCodes('&', config.getString("server.not_set"));
        SERVER_OFFLINE = ChatColor.translateAlternateColorCodes('&', config.getString("server.offline"));
        SERVER_SET = ChatColor.translateAlternateColorCodes('&',config.getString("server.set"));
        SERVER_ALREADY = ChatColor.translateAlternateColorCodes('&',config.getString("server.already"));
    }

    public static void loadConfig(Configuration config) {
        SERVER = config.getString("controlServer");
        TITLE_ENABLED =  config.getBoolean("title.enabled");
        TITLE = ChatColor.translateAlternateColorCodes('&', config.getString("title.title"));
        TITLE_STAY = config.getInt("title.stay");
        TITLE_FADE_IN  = config.getInt("title.fadeIN");
        TITLE_FADE_OUT  = config.getInt("title.fadeOut");
        SUBTITLE_ENABLED = config.getBoolean("subtitle.enabled");
        SUBTITLE = ChatColor.translateAlternateColorCodes('&', config.getString("subtitle.subtitle"));
        SUBTITLE_STAY = config.getInt("subtitle.stay");
        SUBTITLE_FADE_IN = config.getInt("subtitle.fadeIN");
        SUBTITLE_FADE_OUT = config.getInt("subtitle.fadeOut");
        RETURN_STAFFER = config.getBoolean("return.staffer");
        RETURN_HACKER = config.getBoolean("return.hacker");
        CONTROL_STAFFER_COUNT = config.getBoolean("control-staffer-count-enable");
    }

    private static void addDefault(Configuration config, String path, Object value) {
        if (!config.contains(path)) {
            config.set(path, value);
        }
    }
}
