package me.davidetw.controlx.common.platform.proxy.config;

import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.StringConfigValue;

public final class ProxyLanguage {

    private ProxyLanguage() { }

    // TODO: Controllare se sono uguali a quelli nel messages.yml

    public static ConfigValue<String> PREFIX = new StringConfigValue("prefix", "&eControlX&8 &7» ");
    public static ConfigValue<String> INTERNAL_PREFIX = new StringConfigValue("&eControlX&8 &7» ");

    public static ConfigValue<String> ONLY_PLAYER = new StringConfigValue("error.commands.only-player", "%prefix%&cSolo i player possono eseguire questo comando.");
    public static ConfigValue<String> NO_PERMISSION = new StringConfigValue("error.commands.no-permission", "%prefix%&cNon hai il permesso di eseguire questo comando.");

    public static ConfigValue<String> PLAYER_NOT_ONLINE = new StringConfigValue("error.commands.player-not-found", "%prefix%&eIl player &c%hacker%&e non esiste o non e' online!");


}
