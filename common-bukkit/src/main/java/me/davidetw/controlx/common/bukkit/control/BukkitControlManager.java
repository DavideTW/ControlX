package me.davidetw.controlx.common.bukkit.control;

import me.davidetw.controlx.common.control.BaseControlManager;
import me.davidetw.controlx.common.control.model.ControlXPlayerInfo;
import me.davidetw.controlx.common.control.model.CurrentControl;
import me.davidetw.controlx.common.formatter.ControlXDateFormatter;

public final class BukkitControlManager extends BaseControlManager {

    @Override
    public void addCurrentControl(String stafferName, String playerName) {
        currentControls.add(
                new CurrentControl(
                        new ControlXPlayerInfo(stafferName),
                        new ControlXPlayerInfo(playerName),
                        System.currentTimeMillis()
                )
        );
    }

}
