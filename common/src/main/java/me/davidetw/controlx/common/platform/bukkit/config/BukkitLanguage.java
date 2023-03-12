package me.davidetw.controlx.common.platform.bukkit.config;

import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.StringConfigValue;

public interface BukkitLanguage {

    ConfigValue<String> PREFIX = new StringConfigValue("prefix", "&eControlX&8 &7» ");

    ConfigValue<String> RELOADED = new StringConfigValue("message.reload", "&aPlugin reloaded successfully!");

}
