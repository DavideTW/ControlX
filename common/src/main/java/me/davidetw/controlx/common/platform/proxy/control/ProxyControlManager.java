package me.davidetw.controlx.common.platform.proxy.control;

import me.davidetw.controlx.common.control.impl.BaseControlManager;
import me.davidetw.controlx.common.control.objects.ControlXPlayerInfo;
import me.davidetw.controlx.common.control.objects.CurrentControl;
import me.davidetw.controlx.common.platform.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.platform.proxy.control.objects.SavedControl;
import me.davidetw.controlx.common.platform.proxy.plugin.bootstrap.ProxyControlXBootstrap;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public final class ProxyControlManager extends BaseControlManager {

    private final ProxyControlXBootstrap boostrap;
    private final Map<Integer, SavedControl> savedControls; // TODO: Cache e load per 5m. Poi rimuovere
    // Due mappe (String, List<Integer>), una per staffer e una per hacker

    public ProxyControlManager(ProxyControlXBootstrap boostrap) {
        this.boostrap = boostrap;
        savedControls = new HashMap<>();
    }

    @Override
    public void addCurrentControl(String stafferName, String playerName) {
        LocalDateTime now = LocalDateTime.now();
        String time = timeFormatter.format(now);

        currentControls.add(
                new CurrentControl(
                        new ControlXPlayerInfo(stafferName, boostrap.getPlayerServerName(playerName)),
                        new ControlXPlayerInfo(playerName, boostrap.getPlayerServerName(playerName)),
                        time
                )
        );
    }

    @Override
    public int finishCurrentControl(CurrentControl control) {
        removeCurrentControl(control);

        if (ProxyConfig.SAVE_CONTROL_INFO.getValue()) {
            // TODO: Idea. Aggiungere il controllo alla mappa dei savedControl e poi dalla task salvare in base al metodo di saving impostato

        }

        return -1;
    }

}
