package me.davidetw.controlx.common.bukkit.config;

import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.BooleanConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.IntegerConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.StringConfigValue;

public interface BukkitConfig {

    ConfigValue<Integer> TASK_DELAY = new IntegerConfigValue("task-delay", 5);

    ConfigValue<Boolean> CANCEL_MOVE_EVENT = new BooleanConfigValue("enable.playerMoveEvent", false);
    ConfigValue<Boolean> CANCEL_DROP_EVENT = new BooleanConfigValue("enable.playerDropItemEvent", true);
    ConfigValue<Boolean> CANCEL_BREAK_EVENT = new BooleanConfigValue("enable.blockBreakEvent", true);
    ConfigValue<Boolean> CANCEL_PLACE_EVENT = new BooleanConfigValue("enable.blockPlaceEvent", true);
    ConfigValue<Boolean> CANCEL_DAMAGE_BY_ENTITY_EVENT = new BooleanConfigValue("enable.entityDamageByEntityEvent", true);
    ConfigValue<Boolean> CANCEL_DAMAGE_EVENT = new BooleanConfigValue("enable.entityDamage", true);
    ConfigValue<Boolean> CANCEL_FOOD_LEVEL_EVENT = new BooleanConfigValue("enable.foodLevelChange", true);

    ConfigValue<Boolean> ENABLE_CHAT = new BooleanConfigValue("chat.enable", true);
    ConfigValue<Boolean> ENABLE_UNIQUE_CHAT = new BooleanConfigValue("chat.enable-unique", true);
    ConfigValue<Boolean> CHAT_CONSOLE_LOG = new BooleanConfigValue("chat.logger", true);
    ConfigValue<String> CHAT_FORMAT = new StringConfigValue("chat.format", "&7[&cCONTROL&7] &a%type%&7 %name% &7» %message%");
    ConfigValue<String> CHAT_PREFIX_STAFFER = new StringConfigValue("chat.prefix.staffer", "&eStaffer");
    ConfigValue<String> CHAT_PREFIX_HACKER = new StringConfigValue("chat.prefix.hacker", "&cHacker");

    ConfigValue<Boolean> ENABLE_GUI = new BooleanConfigValue("gui.hacker", true);

}
