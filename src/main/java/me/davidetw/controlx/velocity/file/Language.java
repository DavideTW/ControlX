package me.davidetw.controlx.velocity.file;

import me.davidetw.controlx.velocity.utils.Utils;
import me.davidetw.controlx.velocity.utils.object.SpecialMessage;
import net.kyori.adventure.text.event.ClickEvent;

import java.util.*;

public class Language {

    /**
     * Messaggi
     */

    public static String PREFIX = "&eControlX&bVelocity&8 &7» ";
    public static String PREFIX_INTERNAL = "&eControlX&bVelocity&8 &7» ";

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
    public static String CONTROLLING_INFO_MESSAGE = "&eStai controllando il player %hacker%";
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

    public static void loadMessages(Map<String,Object> config) {
        PREFIX = Utils.color((String) config.get("prefix"));

        LinkedHashMap<String,Object> error = (LinkedHashMap<String, Object>) config.get("error");

        ONLY_PLAYER = Utils.color((String) error.get("only-player"));
        NO_PERMISSION = Utils.color((String) error.get("no-permission"));
        CANNOT_CONTROL_YOURSELF = Utils.color((String) error.get("cannot-control-yourself"));
        NOT_IN_CONTROL = Utils.color((String) error.get("not-in-control"));
        ONLY_ONE_CONTROL = Utils.color((String) error.get("only-one-control"));
        COMMAND_NOT_FOUND = Utils.color((String) error.get("command-not-found"));
        DISABLED = Utils.color((String) error.get("function-disabled"));
        NAN = Utils.color((String) error.get("nan"));
        NUMBER_INVALID = Utils.color((String) error.get("number-invalid"));

        LinkedHashMap<String,Object> usage = (LinkedHashMap<String, Object>) config.get("usage");

        CONTROL_USAGE = Utils.color((String) usage.get("control"));
        FINISH_USAGE = Utils.color((String) usage.get("finish"));

        LinkedHashMap<String,Object> player = (LinkedHashMap<String, Object>) config.get("player");

        NOT_LOGGED = Utils.color((String) player.get("isnt-logged"));
        PLAYER_NOT_EXIST = Utils.color((String) player.get("not-exist"));
        PLAYER_EXEMPT = Utils.color((String) player.get("exempt"));
        PLAYER_ALREADY_IN_CONTROL = Utils.color((String) player.get("already-in-control"));
        NON_IN_CONTROL = Utils.color((String) player.get("non-in-control"));
        PLAYER_SLOGGED = Utils.color((String) player.get("slogged"));
        PLAYER_NOT_FOUND = Utils.color((String) player.get("not-found"));

        LinkedHashMap<String,Object> message = (LinkedHashMap<String, Object>) config.get("message");
        LinkedHashMap<String,Object> control = (LinkedHashMap<String, Object>) message.get("control");
        LinkedHashMap<String,Object> controlInfo = (LinkedHashMap<String, Object>) control.get("info");

        CONTROLLING = Utils.color((String) control.get("broadcast"));
        CONTROLLING_INFO_MESSAGE = Utils.color((String) controlInfo.get("message"));
        loadSpecialMessages((LinkedHashMap<String, Object>) controlInfo.get("special-messages"));
        FINISHING = Utils.color((String) message.get("finish"));
        RELOAD = Utils.color((String) message.get("reload"));
        FINISHING_HACKER = Utils.color((String) message.get("finish-hacker"));

        LinkedHashMap<String,Object> server = (LinkedHashMap<String, Object>) config.get("server");

        SERVER_NOT_SET = Utils.color((String) server.get("not-set"));
        SERVER_OFFLINE = Utils.color((String) server.get("offline"));
        SERVER_NULL = Utils.color((String) server.get(null));

        LinkedHashMap<String,Object> top = (LinkedHashMap<String, Object>) config.get("top");

        TOP_HEADER = Utils.color((List<String>) top.get("header"));
        TOP_STAFFER = Utils.color((String) top.get("staffer"));
        TOP_FOOTER = Utils.color((List<String>) top.get("footer"));
        TOP_NO_DATA = Utils.color((String) top.get("no-data"));
        TOP_GET_PLAYER_AMOUNT = Utils.color((String) top.get("get-player"));
        TOP_SET_PLAYER_AMOUNT = Utils.color((String) top.get("set-player"));
        TOP_SET_PLAYER_AMOUNT_ALREADY = Utils.color((String) top.get("set-player-already"));
        TOP_RESET_PLAYER_AMOUNT = Utils.color((String) top.get("reset-player"));
        TOP_LIST_EMPTY = Utils.color((String) top.get("list-empty"));
        TOP_LIST_DELETE = Utils.color((String) top.get("list-delete"));

        LinkedHashMap<String,Object> info = (LinkedHashMap<String, Object>) config.get("info");

        INFO_PLAYER = Utils.color((List<String>) info.get("player-control"));
        INFO_PLAYER_ONLY_1 = Utils.color((List<String>) info.get("player-control-only-1"));
        INFO_DATA_WRONG = Utils.color((String) info.get("data-wrong"));
        INFO_PLAYER_INSPECT = Utils.color((List<String>) info.get("player-control-inspect"));

        LinkedHashMap<String,Object> list = (LinkedHashMap<String, Object>) config.get("list");

        LIST_EMPTY = Utils.color((List<String>) list.get("empty"));
        LIST_HEADER = Utils.color((List<String>) list.get("header"));
        LIST_CONTROL = Utils.color((String) list.get("control"));
        LIST_FOOTER = Utils.color((List<String>) list.get("footer"));
    }

    public static void loadConfig(Map<String,Object> config) {

        LinkedHashMap<String,Object> control = (LinkedHashMap<String, Object>) config.get("control");

        SERVER = (String) control.get("server");

        LinkedHashMap<String,Object> title = (LinkedHashMap<String, Object>) config.get("title");

        TITLE_ENABLED =  (Boolean) title.get("enabled");
        TITLE = Utils.color((String)title.get("title"));
        TITLE_STAY = (int)title.get("stay");
        TITLE_FADE_IN  = (int)title.get("fadein");
        TITLE_FADE_OUT  = (int)title.get("fadeout");

        LinkedHashMap<String,Object> subtitle = (LinkedHashMap<String, Object>) config.get("subtitle");

        SUBTITLE_ENABLED = (boolean)subtitle.get("enabled");
        SUBTITLE = Utils.color((String)subtitle.get("subtitle"));
        SUBTITLE_STAY = (int)subtitle.get("stay");
        SUBTITLE_FADE_IN = (int)subtitle.get("fadein");
        SUBTITLE_FADE_OUT = (int)subtitle.get("fadeout");

        LinkedHashMap<String,Object> returnC = (LinkedHashMap<String, Object>) config.get("return");

        RETURN_STAFFER = (boolean)returnC.get("staffer");
        RETURN_HACKER = (boolean)returnC.get("hacker");

        LinkedHashMap<String,Object> save = (LinkedHashMap<String, Object>) config.get("save");
        LinkedHashMap<String,Object> count = (LinkedHashMap<String, Object>) save.get("count");

        CONTROL_STAFFER_COUNT = (boolean)count.get("staffer-control");
        CALC_TOP_TIME = (int)count.get("top-time");
        CALC_CONSOLE_LOG = (boolean) count.get("console-log");
        SAVE_CONTROL = (boolean)save.get("control-info");

        LinkedHashMap<String,Object> command = (LinkedHashMap<String, Object>) control.get("command");

        BLOCK_COMMANDS = (boolean)command.get("deny");
        COMMAND_WHITELIST = (List<String>) command.get("whitelist");
        CONTROL_ALIASES = (List<String>)command.get("alias");
        CONTROL_SLOG_COMMANDS = (List<String>)command.get("disconnect");

        LANG = ((String) config.get("language")).toLowerCase();

        LinkedHashMap<String,Object> database = (LinkedHashMap<String, Object>) config.get("database");

        DBTYPE = (String)database.get("type");

        LinkedHashMap<String,Object> mysql = (LinkedHashMap<String, Object>) database.get("MySQL");

        if (DBTYPE.equals("MySQL")){
            SQLHOST = (String)mysql.get("host");
            SQLDATABASE = (String)mysql.get("database");
            SQLUSERNAME = (String)mysql.get("username");
            SQLPASSWORD = (String)mysql.get("password");
            SQLPORT = (int)mysql.get("port");
        }
    }

    private static void loadSpecialMessages(Map<String, Object> messages){
        CONTROLLING_INFO_SPECIAL_MESSAGES.clear();

        for(String special : messages.keySet()){
            LinkedHashMap<String,Object> specialOb = (LinkedHashMap<String, Object>) messages.get(special);

            String text = Utils.color((String) specialOb.get("text"));
            String hover = Utils.color((String) specialOb.get("hover"));
            String clickAction = (String) specialOb.get("clickAction");
            String clickMessage = (String) specialOb.get("clickMessage");

            SpecialMessage message = new SpecialMessage(text, hover, ClickEvent.Action.valueOf(clickAction),clickMessage);

            CONTROLLING_INFO_SPECIAL_MESSAGES.add(message);
        }
    }

}
