package me.davidetw.controlx.common.bukkit.control;

import me.davidetw.controlx.common.control.impl.BaseControlManager;
import me.davidetw.controlx.common.control.objects.ControlXPlayerInfo;
import me.davidetw.controlx.common.control.objects.CurrentControl;

import java.time.LocalDateTime;

public final class BukkitControlManager extends BaseControlManager {

    @Override
    public void addCurrentControl(String stafferName, String playerName) {
        LocalDateTime now = LocalDateTime.now();
        String time = timeFormatter.format(now);

        currentControls.add(
                new CurrentControl(
                        new ControlXPlayerInfo(stafferName),
                        new ControlXPlayerInfo(playerName),
                        time
                )
        );
    }

}
