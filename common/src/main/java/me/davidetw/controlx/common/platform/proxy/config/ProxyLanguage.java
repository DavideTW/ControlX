package me.davidetw.controlx.common.platform.proxy.config;

import me.davidetw.controlx.common.file.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.file.config.abstraction.impl.StringConfigValue;

public final class ProxyLanguage {

    public static ConfigValue<String> PREFIX = new StringConfigValue("prefix", "&eControlX&8 &7» ");
    public static ConfigValue<String> INTERNAL_PREFIX = new StringConfigValue("&eControlX&8 &7» ");

    public static ConfigValue<String> ONLY_PLAYER = new StringConfigValue("error.only-player", "");


}
