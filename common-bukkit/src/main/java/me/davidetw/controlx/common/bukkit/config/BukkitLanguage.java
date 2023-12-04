package me.davidetw.controlx.common.bukkit.config;

import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.StringConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.StringListConfigValue;

import java.util.Arrays;
import java.util.List;

public interface BukkitLanguage {

    ConfigValue<String> PREFIX = new StringConfigValue("prefix", "&eControlX&8 &7» ");

    ConfigValue<String> RELOADED = new StringConfigValue("success.reload", "%prefix%&aPlugin reloaded successfully!");
    ConfigValue<String> LOCATION_SAVED = new StringConfigValue("success.location.saved", "%prefix%&eLocation number %num% &a%type%&e saved!");
    ConfigValue<String> LOCATION_REMOVED = new StringConfigValue("success.location.removed", "%prefix%&eLocation number %num%&e removed!");
    ConfigValue<String> LOCATION_TELEPORTED = new StringConfigValue("success.location.teleported", "%prefix%&eTeleported to the position %num% &a%type%!");

    ConfigValue<List<String>> LOCATION_LIST = new StringListConfigValue(
            "success.location.list",
            Arrays.asList(
                    "&7- &e%key% %valid% &7- %free%",
                    "&eHacker Location: &7%location-hacker%",
                    "&eStaffer Location: &7%location-staffer%",
                    "&eStaffer: %staffer%",
                    "&eHacker: %hacker%"
            )
    );

    ConfigValue<String> NOT_A_NUMBER = new StringConfigValue("error.not-a-number", "%prefix%&cThe string %string% does not seem a valid number.");
    ConfigValue<String> LOCATION_NOT_FOUND = new StringConfigValue("error.location.not-found", "%prefix%&cThe location &e%num%&a%type%&c was not found.");
    ConfigValue<String> LOCATION_NOT_SET = new StringConfigValue("error.location.not-set", "%prefix%&cLocation number %num% &a%type%&c is not setted!");
    ConfigValue<String> NO_LOCATIONS = new StringConfigValue("error.location.empty", "%prefix%&cThere are no locations setted.");

    ConfigValue<String> NO_PERMISSION = new StringConfigValue("error.no-permission", "%prefix%&cYou don't have the permission to do this.");
    ConfigValue<String> ONLY_PLAYER = new StringConfigValue("error.only-player", "%prefix%&cOnly players can execute this command.");


}
