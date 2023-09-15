package me.davidetw.controlx.common.bukkit.control;

import me.davidetw.controlx.common.control.BaseControlManager;
import me.davidetw.controlx.common.control.model.ControlXPlayerInfo;
import me.davidetw.controlx.common.control.model.CurrentControl;

import java.time.LocalDateTime;

public final class BukkitControlManager extends BaseControlManager {

    @Override
    public void addCurrentControl(String stafferName, String playerName) {
        LocalDateTime now = LocalDateTime.now();
        String time = BaseControlManager.FORMATTER.format(now);

        currentControls.add(
                new CurrentControl(
                        new ControlXPlayerInfo(stafferName),
                        new ControlXPlayerInfo(playerName),
                        time
                )
        );
    }

}
