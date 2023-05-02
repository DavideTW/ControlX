package me.davidetw.controlx.common.platform.proxy.control;

import me.davidetw.controlx.common.control.impl.BaseControlManager;
import me.davidetw.controlx.common.control.objects.ControlXPlayerInfo;
import me.davidetw.controlx.common.control.objects.CurrentControl;
import me.davidetw.controlx.common.platform.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.platform.proxy.control.objects.SavedControl;
import me.davidetw.controlx.common.platform.proxy.plugin.bootstrap.ProxyControlXBootstrap;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProxyControlManager extends BaseControlManager {

    private final ProxyControlXBootstrap boostrap;
    private final Map<Integer, SavedControl> savedControls; // TODO: Cache e load per 5m. Poi rimuovere
    private final Map<String, List<Integer>> stafferControls;

    // Due mappe (String, List<Integer>), una per staffer e una per hacker

    // Inserire nello storage del controllo il server dell'hacker originario

    // Salvare su file ogni hacker e controlli forse è troppo???
    // Salvare solo staffer e il loro int del controlllo?
    // E cosi come cazzo fai se uno vuole sapere i controlli di un hacker?

    public ProxyControlManager(ProxyControlXBootstrap boostrap) {
        this.boostrap = boostrap;
        this.savedControls = new HashMap<>();
        this.stafferControls = new HashMap<>();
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

    private Map<String, Integer> getStaffersTop() {
        Map<String, Integer> staffersTop = new HashMap<>();

        int nTop = Math.min(10, stafferControls.size());
        if (nTop == 0){
            return staffersTop;
        }

        for (int i = 0; i < nTop; i++) {

        }

        return staffersTop;
    }

}
