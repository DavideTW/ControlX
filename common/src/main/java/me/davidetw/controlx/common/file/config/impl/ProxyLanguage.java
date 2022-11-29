package me.davidetw.controlx.common.file.config.impl;

import me.davidetw.controlx.common.file.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.file.config.abstraction.impl.StringConfigValue;

public class ProxyLanguage { // TODO: Spostare in package abstract Proxy e creare BukkitLanguage

    public static ConfigValue<String> PREFIX = new StringConfigValue("prefix", "&eControlX&8 &7» ");
    public static ConfigValue<String> INTERNAL_PREFIX = new StringConfigValue("&eControlX&8 &7» ");

}
