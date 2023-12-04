package me.davidetw.controlx.common.bukkit.gui.action.impl;

import me.davidetw.controlx.common.bukkit.gui.action.BaseGuiAction;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.control.model.CurrentControl;
import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;

import java.util.Optional;

public final class MessageGuiAction extends BaseGuiAction {

    @Override
    public String getType() {
        return "MESSAGE";
    }

    @Override
    public void accept(BukkitControlXPlugin plugin, HumanEntity entity) {
        Optional<CurrentControl> controlFromPlayer = plugin.getControlManager().getControlFromPlayer(entity.getName());
        if (!controlFromPlayer.isPresent()) return;

        CurrentControl currentControl = controlFromPlayer.get();
        String stafferName = currentControl.getStafferInfo().getPlayerName();
        Player staffer = Bukkit.getPlayerExact(stafferName);

        if (staffer == null || !staffer.isOnline()) return;

        staffer.sendMessage(getValue().replace("%hacker%", entity.getName()));
    }

}
