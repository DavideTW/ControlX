package me.davidetw.controlx.common.bukkit.gui.action.impl;

import me.davidetw.controlx.common.bukkit.gui.action.BaseGuiAction;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import org.bukkit.entity.HumanEntity;

public final class CommandGuiAction extends BaseGuiAction {

    @Override
    public String getType() {
        return "COMMAND";
    }

    @Override
    public void accept(BukkitControlXPlugin plugin, HumanEntity entity) {
        plugin.getBoostrap().executeConsoleCommand(getValue()
                .replace("%hacker%", entity.getName()));
    }

}

