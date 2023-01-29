package me.davidetw.controlx.common.platform.proxy.config;

import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.StringConfigValue;

public interface ProxyLanguage {

    // TODO: Controllare se sono uguali a quelli nel messages.yml

    // TODO: Dopo l'update 1.2.0 riworkare i messaggi pls

    ConfigValue<String> PREFIX = new StringConfigValue("prefix", "&eControlX&8 &7» ");
    ConfigValue<String> INTERNAL_PREFIX = new StringConfigValue("&eControlX&8 &7» ");

    ConfigValue<String> ONLY_PLAYER = new StringConfigValue("error.only-player", "%prefix%&cSolo i player possono eseguire questo comando.");
    ConfigValue<String> NO_PERMISSION = new StringConfigValue("error.no-permission", "%prefix%&cNon hai il permesso di eseguire questo comando.");

    ConfigValue<String> PLAYER_NOT_ONLINE = new StringConfigValue("player.not-found", "%prefix%&eIl player &c%hacker%&e non esiste o non e' online!");
    ConfigValue<String> PLAYER_NOT_IN_CONTROL = new StringConfigValue("player.non-in-control", "%prefix%&eIl player &c%hacker%&e non risulta in controllo!");

    ConfigValue<String> FINISH_STAFFERS = new StringConfigValue("message.finish", "%prefix%&e%staff%&c ha finito di controllare &4%hacker%.");
    ConfigValue<String> FINISH_HACKER = new StringConfigValue("message.finish-hacker", "%prefix%&aControllo terminato. Grazie della pazienza!");

    ConfigValue<String> SERVER_NOT_SET = new StringConfigValue("server.not-set", "%prefix%&eThe server of controls is not set. Configure it via config.yml!");

}
