package me.davidetw.controlx.common.bukkit.config;

import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.BooleanConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.IntegerConfigValue;

public interface BukkitConfig {

    ConfigValue<Integer> TASK_DELAY = new IntegerConfigValue("task-delay", 5);

    ConfigValue<Boolean> CANCEL_MOVE_EVENT = new BooleanConfigValue("enable.playerMoveEvent", false);
    ConfigValue<Boolean> CANCEL_DROP_EVENT = new BooleanConfigValue("enable.playerDropItemEvent", true);
    ConfigValue<Boolean> CANCEL_BREAK_EVENT = new BooleanConfigValue("enable.blockBreakEvent", true);
    ConfigValue<Boolean> CANCEL_PLACE_EVENT = new BooleanConfigValue("enable.blockPlaceEvent", true);
    ConfigValue<Boolean> CANCEL_DAMAGE_BY_ENTITY_EVENT = new BooleanConfigValue("enable.entityDamageByEntityEvent", true);
    ConfigValue<Boolean> CANCEL_DAMAGE_EVENT = new BooleanConfigValue("enable.entityDamage", true);

}
