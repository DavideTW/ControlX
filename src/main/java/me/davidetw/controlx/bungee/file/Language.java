package me.davidetw.controlx.bungee.file;

import me.davidetw.controlx.bungee.utils.Utils;
import me.davidetw.controlx.bungee.utils.object.SpecialMessage;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.config.Configuration;

import java.util.*;

public class Language {

    /**
     * Messaggi
     */

    public static String PREFIX = "&eControlX&bBungee&8 &7» ";
    public static String PREFIX_INTERNAL = "&eControlX&bBungee&8 &7» ";

    public static String ONLY_PLAYER = "&cSolo i player possono eseguire questo comando.";
    public static String NO_PERMISSION = "&cNon hai il permesso di eseguire questo comando.";
    public static String CANNOT_CONTROL_YOURSELF = "&cNon puoi controllare te stesso!";
    public static String NOT_IN_CONTROL = "&cNon puoi useguire comandi in controllo!";
    public static String ONLY_ONE_CONTROL = "&cSei gia' in un controllo con %4%hacker%,&efinisci quel controllo con &a/Finish %hacker%";
    public static String COMMAND_NOT_FOUND = "&cComando non trovato. &aPer vedere tutti i comandi disponibili utilizza &a/BControlX&a.";
    public static String DISABLED = "&cFunzione disablitata da config.";
    public static String NAN = "&4%string%&c non risulta un numero valido.";
    public static String NUMBER_INVALID = "&4%number%&c non e' un numero valido!";

    public static String CONTROL_USAGE = "&eUsa: &d/control <nomePlayer>&e.";
    public static String FINISH_USAGE = "&eUsa &d/finish <nomePlayer>&e.";

    public static String NOT_LOGGED = "&eIl player &c%hacker%&e non e' loggato!";
    public static String PLAYER_NOT_EXIST = "&eIl player &c%hacker%&e non esiste o non e' online!";
    public static String PLAYER_EXEMPT = "&eNon puoi controllare il player &c%hacker%.";
    public static String PLAYER_ALREADY_IN_CONTROL = "&eIl player &c%hacker%&e risulta gia' in controllo.";
    public static String NON_IN_CONTROL = "%hacker% non risulta in controllo.";
    public static String PLAYER_SLOGGED = "&eControllo finito, &c%hacker%&e ha sloggato dal network!";
    public static String PLAYER_NOT_FOUND = "&cPlayer &4%name%&c non trovato.";

    public static String CONTROLLING = "&e%staff%&c sta controllando &4%hacker%.";
    public static String CONTROLLING_INFO_MESSAGE = "&eYou are checking the player: %hacker%";
    public static List<SpecialMessage> CONTROLLING_INFO_SPECIAL_MESSAGES = new ArrayList<>();
    public static String FINISHING = "&e%staff%&c ha finito di controllare &4%hacker%.";
    public static String FINISHING_HACKER = "&aControllo terminato. Grazie della pazienza!";
    public static String RELOAD = "&aPlugin ricaricato correttamente!";

    public static String SERVER_NOT_SET = "&eIl server dei controlli non risulta settato. Settalo nel config.";
    public static String SERVER_OFFLINE = "&cIl server dei &econtrolli&c risulta &4offline&e.";
    public static String SERVER_NULL = "&cIl server dei &econtrolli&c risulta &4nullo&e. &cControlla il config";
    //public static String SERVER_SET = "&eHai impostato &a&n%server%&r&e come server dei controlli.";
    //public static String SERVER_ALREADY = "&a&n%server%&r&e e' gia' settato come server dei controlli.";

    public static List<String> TOP_HEADER = new ArrayList<>();
    public static String TOP_STAFFER = "     &e%pos%° &7| &b%staffer% &7- &a%amount%&b";
    public static List<String> TOP_FOOTER = new ArrayList<>();
    public static String TOP_NO_DATA = "&cNon ci sono staffer da mostrare.";
    public static String TOP_GET_PLAYER_AMOUNT = "&aIl player &e%name%&a ha effettuato &c%count%&a controlli.";
    public static String TOP_SET_PLAYER_AMOUNT = "&aHai impostato i controlli di &e%name%&a a &c%count%.";
    public static String TOP_SET_PLAYER_AMOUNT_ALREADY = "&cIl player &4%name%&c possiede gia' &4%count%&c controlli.";
    public static String TOP_RESET_PLAYER_AMOUNT = "&cHai resettato i controlli di &e%name%.";
    public static String TOP_LIST_EMPTY = "&cLa lista e' gia' vuota!";
    public static String TOP_LIST_DELETE = "&aLista controlli &cresettata.";

    public static List<String> INFO_PLAYER = new ArrayList<>();
    public static List<String> INFO_PLAYER_ONLY_1 = new ArrayList<>();
    public static String INFO_DATA_WRONG = "&cIl player &4%name%&c possiede solo &a%count%&c controlli.";
    public static List<String> INFO_PLAYER_INSPECT = new ArrayList<>();

    public static List<String> LIST_EMPTY = new ArrayList<>();
    public static List<String> LIST_HEADER = new ArrayList<>();
    public static String LIST_CONTROL = "";
    public static List<String> LIST_FOOTER = new ArrayList<>();

    /**
     * Config
     */

    public static String SERVER = "DEFAULT";

    public static boolean TITLE_ENABLED = true;
    public static boolean SUBTITLE_ENABLED = true;

    public static String TITLE = "&4Controllo Hack!";
    public static int TITLE_STAY = 100;
    public static int TITLE_FADE_IN = 10;
    public static int TITLE_FADE_OUT = 10;

    public static String SUBTITLE = "&cNon sloggare!";
    public static int SUBTITLE_STAY = 100;
    public static int SUBTITLE_FADE_IN = 10;
    public static int SUBTITLE_FADE_OUT = 10;

    public static boolean RETURN_STAFFER = true;
    public static boolean RETURN_HACKER = true;

    public static boolean CONTROL_STAFFER_COUNT = true;
    public static int CALC_TOP_TIME = 1800;
    public static boolean CALC_CONSOLE_LOG = true;

    public static boolean SAVE_CONTROL = true;

    public static boolean BLOCK_COMMANDS = true;
    public static List<String> COMMAND_WHITELIST = new ArrayList<>();
    public static List<String> CONTROL_ALIASES = new ArrayList<>();
    public static List<String> CONTROL_SLOG_COMMANDS = new ArrayList<>();

    public static String LANG = "en";

    public static String DBTYPE = "FILE";
    public static String SQLHOST = "localhost";
    public static String SQLDATABASE = "ControlX";
    public static String SQLUSERNAME = "root";
    public static String SQLPASSWORD = "";
    public static int SQLPORT = 3306;

    public static void loadMessages(Configuration config) {
        PREFIX = Utils.color(config.getString("prefix"));

        ONLY_PLAYER = Utils.color(config.getString("error.only-player"));
        NO_PERMISSION = Utils.color(config.getString("error.no-permission"));
        CANNOT_CONTROL_YOURSELF = Utils.color(config.getString("error.cannot-control-yourself"));
        NOT_IN_CONTROL = Utils.color(config.getString("error.not-in-control"));
        ONLY_ONE_CONTROL = Utils.color(config.getString("error.only-one-control"));
        COMMAND_NOT_FOUND = Utils.color(config.getString("error.command-not-found"));
        DISABLED = Utils.color(config.getString("error.function-disabled"));
        NAN = Utils.color(config.getString("error.nan"));
        NUMBER_INVALID = Utils.color(config.getString("error.number-invalid"));

        CONTROL_USAGE = Utils.color(config.getString("usage.control"));
        FINISH_USAGE = Utils.color(config.getString("usage.finish"));

        NOT_LOGGED = Utils.color(config.getString("player.isnt-logged"));
        PLAYER_NOT_EXIST = Utils.color(config.getString("player.not-exist"));
        PLAYER_EXEMPT = Utils.color(config.getString("player.exempt"));
        PLAYER_ALREADY_IN_CONTROL = Utils.color(config.getString("player.already-in-control"));
        NON_IN_CONTROL = Utils.color(config.getString("player.non-in-control"));
        PLAYER_SLOGGED = Utils.color(config.getString("player.slogged"));
        PLAYER_NOT_FOUND = Utils.color(config.getString("player.not-found"));

        CONTROLLING = Utils.color(config.getString("message.control.broadcast"));
        CONTROLLING_INFO_MESSAGE = Utils.color(config.getString("message.control.info.message"));
        Configuration messages = config.getSection("message.control.info.special-messages");
        loadSpecialMessages(messages);
        FINISHING = Utils.color(config.getString("message.finish"));
        RELOAD = Utils.color(config.getString("message.reload"));
        FINISHING_HACKER = Utils.color(config.getString("message.finish-hacker"));

        SERVER_NOT_SET = Utils.color(config.getString("server.not-set"));
        SERVER_OFFLINE = Utils.color(config.getString("server.offline"));
        SERVER_NULL = Utils.color(config.getString("server.null"));
        //SERVER_SET = Utils.color(config.getString("server.set"));
        //SERVER_ALREADY = Utils.color(config.getString("server.already"));

        TOP_HEADER = Utils.color(config.getStringList("top.header"));
        TOP_STAFFER = Utils.color(config.getString("top.staffer"));
        TOP_FOOTER = Utils.color(config.getStringList("top.footer"));
        TOP_NO_DATA = Utils.color(config.getString("top.no-data"));
        TOP_GET_PLAYER_AMOUNT = Utils.color(config.getString("top.get-player"));
        TOP_SET_PLAYER_AMOUNT = Utils.color(config.getString("top.set-player"));
        TOP_SET_PLAYER_AMOUNT_ALREADY = Utils.color(config.getString("top.set-player-already"));
        TOP_RESET_PLAYER_AMOUNT = Utils.color(config.getString("top.reset-player"));
        TOP_LIST_EMPTY = Utils.color(config.getString("top.list-empty"));
        TOP_LIST_DELETE = Utils.color(config.getString("top.list-delete"));

        INFO_PLAYER = Utils.color(config.getStringList("info.player-control"));
        INFO_PLAYER_ONLY_1 = Utils.color(config.getStringList("info.player-control-only-1"));
        INFO_DATA_WRONG = Utils.color(config.getString("info.data-wrong"));
        INFO_PLAYER_INSPECT = Utils.color(config.getStringList("info.player-control-inspect"));

        LIST_EMPTY = Utils.color(config.getStringList("list.empty"));
        LIST_HEADER = Utils.color(config.getStringList("list.header"));
        LIST_CONTROL = Utils.color(config.getString("list.control"));
        LIST_FOOTER = Utils.color(config.getStringList("list.footer"));
    }

    public static void loadConfig(Configuration config) {
        SERVER = config.getString("control.server");
        TITLE_ENABLED =  config.getBoolean("title.enabled");
        TITLE = Utils.color(config.getString("title.title"));
        TITLE_STAY = config.getInt("title.stay");
        TITLE_FADE_IN  = config.getInt("title.fadeIN");
        TITLE_FADE_OUT  = config.getInt("title.fadeOut");
        SUBTITLE_ENABLED = config.getBoolean("subtitle.enabled");
        SUBTITLE = Utils.color(config.getString("subtitle.subtitle"));
        SUBTITLE_STAY = config.getInt("subtitle.stay");
        SUBTITLE_FADE_IN = config.getInt("subtitle.fadeIN");
        SUBTITLE_FADE_OUT = config.getInt("subtitle.fadeOut");
        RETURN_STAFFER = config.getBoolean("return.staffer");
        RETURN_HACKER = config.getBoolean("return.hacker");
        CONTROL_STAFFER_COUNT = config.getBoolean("save.count.staffer-control");
        CALC_TOP_TIME = config.getInt("save.count.top-time");
        CALC_CONSOLE_LOG = config.getBoolean("save.count.console-log");
        SAVE_CONTROL = config.getBoolean("save.control-info");
        BLOCK_COMMANDS = config.getBoolean("control.command.deny");
        COMMAND_WHITELIST = config.getStringList("control.command.whitelist");
        CONTROL_ALIASES = config.getStringList("control.command.alias");
        CONTROL_SLOG_COMMANDS = config.getStringList("control.command.disconnect");
        LANG = config.getString("language").toLowerCase();
        DBTYPE = config.getString("database.type");
        if (DBTYPE.equals("MySQL")){
            SQLHOST = config.getString("database.MySQL.host");
            SQLDATABASE = config.getString("database.MySQL.database");
            SQLUSERNAME = config.getString("database.MySQL.username");
            SQLPASSWORD = config.getString("database.MySQL.password");
            SQLPORT = config.getInt("database.MySQL.port");
        }
    }

    private static void loadSpecialMessages(Configuration messages){
        CONTROLLING_INFO_SPECIAL_MESSAGES.clear();
        for(String special : messages.getKeys()){
            String text = Utils.color(messages.getString(special + "." + "text"));
            String hover = Utils.color(messages.getString(special + "." + "hover"));
            String clickAction = messages.getString(special + "." +"clickAction");
            String clickMessage = messages.getString(special + "." +"clickMessage");

            SpecialMessage message = new SpecialMessage(text, hover, ClickEvent.Action.valueOf(clickAction),clickMessage);

            CONTROLLING_INFO_SPECIAL_MESSAGES.add(message);
        }
    }

}
