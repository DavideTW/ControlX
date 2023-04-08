package me.davidetw.controlx.common.bukkit.gui.action.impl;

import me.davidetw.controlx.common.bukkit.gui.action.BaseAction;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import org.bukkit.entity.HumanEntity;

public final class BungeeCommandAction extends BaseAction {

    @Override
    public String getType() {
        return "BUNGEE_COMMAND";
    }

    @Override
    public void accept(BukkitControlXPlugin plugin, HumanEntity entity) {
        // TODO: Utils for sending plugin message
    }

}
