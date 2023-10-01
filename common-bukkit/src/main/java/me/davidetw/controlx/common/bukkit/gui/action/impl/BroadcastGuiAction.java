package me.davidetw.controlx.common.bukkit.gui.action.impl;

import me.davidetw.controlx.common.bukkit.gui.action.BaseGuiAction;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import org.bukkit.Server;
import org.bukkit.entity.HumanEntity;

public final class BroadcastGuiAction extends BaseGuiAction {

    @Override
    public String getType() {
        return "BROADCAST";
    }

    @Override
    public void accept(BukkitControlXPlugin plugin, HumanEntity entity) {
        Server server = plugin.getJavaPlugin().getServer();

        server.broadcastMessage(getValue()
                .replace("%hacker%", entity.getName()));
    }

}
