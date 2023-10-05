package me.davidetw.controlx.common.proxy.config;

import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.FastCommandListConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.StringConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.StringListConfigValue;
import me.davidetw.controlx.common.config.abstraction.model.FastCommand;
import net.kyori.adventure.text.event.ClickEvent;

import java.util.List;

public interface ProxyLanguage {

    // TODO: Controllare se sono uguali a quelli nel messages.yml

    ConfigValue<String> PREFIX = new StringConfigValue("prefix", "&eControlX&8 &7» ");
    ConfigValue<String> INTERNAL_PREFIX = new StringConfigValue("&eControlX&8 &7» ");

    ConfigValue<String> ONLY_PLAYER = new StringConfigValue("error.only-player", "%prefix%&cSolo i player possono eseguire questo comando.");
    ConfigValue<String> NO_PERMISSION = new StringConfigValue("error.no-permission", "%prefix%&cNon hai il permesso di eseguire questo comando.");
    ConfigValue<String> CANNOT_CONTROL_YOURSELF = new StringConfigValue("error.cannot-control-yourself", "%prefix%&cNon puoi controllare te stesso!");
    ConfigValue<String> ONLY_ONE_CONTROL = new StringConfigValue("error.only-one-control", "%prefix%&cSei gia'' in un controllo con &4%hacker%&e! Finisci prima quel controllo!");
    ConfigValue<String> CANT_COMMAND_IN_CONTROL = new StringConfigValue("error.not-in-control", "%prefix%&cNon puoi usare comandi in controllo!");
    ConfigValue<String> WRONG_INDEX_NUMBER = new StringConfigValue("error.wrong-index-number", "%prefix%&cIl numero %num% non risulta un indice valido!");

    ConfigValue<String> PLAYER_NOT_ONLINE = new StringConfigValue("player.not-exist", "%prefix%&eIl player &c%hacker%&e non e' online!");
    ConfigValue<String> PLAYER_NOT_FOUND = new StringConfigValue("player.not-found", "%prefix%&eIl player &c%name%&e non e' stato trovato!");
    ConfigValue<String> PLAYER_NOT_IN_CONTROL = new StringConfigValue("player.non-in-control", "%prefix%&eIl player &c%hacker%&e non risulta in controllo!");
    ConfigValue<String> PLAYER_EXEMPT = new StringConfigValue("player.exempt", "%prefix%&eNon puoi controllare il player &c%hacker%.");
    ConfigValue<String> PLAYER_ALREADY_UNDER_CONTROL = new StringConfigValue("player.already-in-control", "%prefix%&eIl player &c%hacker%&e risulta gia' in controllo.");
    ConfigValue<String> PLAYER_SLOGGED = new StringConfigValue("player.slogged", "%prefix%&eControl finished, &c%hacker%&e has quit!");

    ConfigValue<String> FINISH_STAFFERS = new StringConfigValue("message.finish", "%prefix%&e%staff%&c ha finito di controllare &4%hacker%.");
    ConfigValue<String> RELOADED = new StringConfigValue("message.reload", "%prefix%&ePlugin ricaricato con successo!");
    ConfigValue<String> CONTROL_BROADCAST = new StringConfigValue("message.control.broadcast", "%prefix%&e%staff%&c sta controllando &4%hacker%.");
    ConfigValue<String> CONTROL_INFO_MESSAGE = new StringConfigValue("message.control.info.message", "%prefix&eYou are checking the player: %hacker%");
    ConfigValue<List<FastCommand>> CONTROL_FAST_COMMANDS = new FastCommandListConfigValue(
            "message.control.info.special-messages",
            List.of(new FastCommand(
                            "&7[&cCHEAT&7]",
                            "&aClick here to suggest the command of ban for cheating.",
                            ClickEvent.Action.SUGGEST_COMMAND,
                            "/Ban %hacker% Cheating"
                    )
            )
    );
    ConfigValue<String> FINISH_HACKER = new StringConfigValue("message.finish-hacker", "%prefix%&aControllo terminato. Grazie della pazienza!");

    ConfigValue<String> SERVER_NOT_SET = new StringConfigValue("server.not-set", "%prefix%&eIl server dei controlli non risulta impostato.");
    ConfigValue<String> SERVER_OFFLINE = new StringConfigValue("server.offline", "%prefix%&cIl server dei &econtrolli&c risulta &4offline&e.");

    ConfigValue<String> TOP_EMPTY = new StringConfigValue("top.no-data", "%prefix%&cThere are no staffer to show.");
    ConfigValue<List<String>> TOP_HEADER = new StringListConfigValue(
            "top.header",
            List.of(
                    "&7&m|+--------------|+&r &e&lSTAFFER &b&lTOP &7&m+|--------------+|",
                    ""
            )
    );
    ConfigValue<String> TOP_STAFFER = new StringConfigValue("top.staffer", "     &e%pos%° &7| &b%staffer% &7- &a%amount%&b");

    ConfigValue<List<String>> TOP_FOOTER = new StringListConfigValue(
            "top.footer",
            List.of(
                    "",
                    "&7&m|+--------------|+&r &e&lSTAFFER &b&lTOP &7&m+|--------------+|"
            )
    );

    ConfigValue<List<String>> INFO_STAFFER_CONTROLS = new StringListConfigValue(
            "info.staffer-control",
            List.of(
                    "&7&m|+--------------|+&r &e&lSTAFFER &b&lINFO &7&m+|--------------+|",
                    "",
                    " • &dStaffer &7» &9&n%name%",
                    "",
                    " • &5Controls &7» &d%num%",
                    " • &5First control &7» &d%data-first% (%diff-date-first%)",
                    " • &5Last control &7» &d%data-last% (%diff-date-last%)",
                    "",
                    "&7&m|+--------------|+&r &e&lSTAFFER &b&lINFO &7&m+|--------------+|"
            )
    );

    ConfigValue<List<String>> INFO_CONTROL = new StringListConfigValue(
            "info.control",
            List.of(
                    "&7&m|+--------------|+&r &e&lCONTROL &b&lINFO &7&m+|--------------+|",
                    "",
                    " • &dPlayer &7» &9%name%",
                    " • &5Staffer &7» &d%staffer%",
                    " • &dControl number &7» &b%num%",
                    "",
                    " • &5Date start &7» &d%data-start% (%diff-date-first%)",
                    " • &5Date end &7» &d%data-end% (%diff-date-last%)",
                    "",
                    "&7&m|+--------------|+&r &e&lCONTROL &b&lINFO &7&m+|--------------+|"
            )
    );

    ConfigValue<List<String>> INFO_PLAYER_CONTROLS = new StringListConfigValue(
            "info.player-control",
            List.of(
                    "&7&m|+--------------|+&r &e&lPLAYER &b&lINFO &7&m+|--------------+|",
                    "",
                    " • &dPlayer &7» &9&n%name%",
                    "",
                    " • &5Controls &7» &d%num%",
                    " • &5First control &7» &d%data-first% (%diff-date-first%)",
                    " • &5Last control &7» &d%data-last% (%diff-date-last%)",
                    "",
                    "&7&m|+--------------|+&r &e&lSTAFFER &b&lINFO &7&m+|--------------+|"
            )
    );

    ConfigValue<List<String>> LIST_EMPTY = new StringListConfigValue(
            "list.empty",
            List.of(
                    "&7&m|+--------------|+&r &e&lCONTROL &b&lLIST &7&m+|--------------+|",
                    "",
                    "&cAt the moment there are no controls in progress.",
                    "",
                    "&7&m|+--------------|+&r &e&lCONTROL &b&lLIST &7&m+|--------------+|"
            )
    );
    ConfigValue<List<String>> LIST_HEADER = new StringListConfigValue(
            "list.header",
            List.of(
                    "&7&m|+--------------|+&r &e&lCONTROL &b&lLIST &7&m+|--------------+|",
                    "",
                    "&aAt the moment there are &c%num%&a controls in progress.",
                    "",
                    "&7&m|+--------------|+&r &e&lCONTROL &b&lLIST &7&m+|--------------+|"
            )
    );
    ConfigValue<String> LIST_CONTROL = new StringConfigValue("list.control", "     &e%staffer% &7--> &c%hacker%");
    ConfigValue<List<String>> LIST_FOOTER = new StringListConfigValue(
            "list.foooter",
            List.of(
                    "",
                    "&7&m|+--------------|+&r &e&lCONTROL &b&lLIST &7&m+|--------------+|"
            )
    );

}
