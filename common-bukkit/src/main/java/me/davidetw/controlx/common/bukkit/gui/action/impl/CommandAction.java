package me.davidetw.controlx.common.bukkit.gui.action.impl;

import me.davidetw.controlx.common.bukkit.gui.action.BaseAction;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import org.bukkit.Server;
import org.bukkit.entity.HumanEntity;

public final class CommandAction extends BaseAction {

    @Override
    public String getType() {
        return "COMMAND";
    }

    @Override
    public void accept(BukkitControlXPlugin plugin, HumanEntity entity) {
        Server server = plugin.getJavaPlugin().getServer();

        server.dispatchCommand(server.getConsoleSender(), getValue().replace("%hacker%", entity.getName()));
    }

}

