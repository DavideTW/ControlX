package me.davidetw.controlx.common.platform.proxy.control;

import me.davidetw.controlx.common.platform.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.platform.proxy.control.objects.ControlXPlayerInfo;
import me.davidetw.controlx.common.platform.proxy.control.objects.CurrentControl;
import me.davidetw.controlx.common.platform.proxy.control.objects.SavedControl;
import me.davidetw.controlx.common.platform.proxy.plugin.bootstrap.ProxyControlXBootstrap;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public final class BaseControlManager implements ControlManager {

    private final ProxyControlXBootstrap boostrap;
    private final List<CurrentControl> currentControls;
    private final Map<Integer, SavedControl> savedControls; // TODO: Cache e load per 5m. Poi rimuovere

    private final DateTimeFormatter timeFormatter;

    public BaseControlManager(ProxyControlXBootstrap boostrap) {
        this.boostrap = boostrap;
        currentControls = new ArrayList<>();
        savedControls = new HashMap<>();

        timeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
    }

    @Override
    public Optional<CurrentControl> getControlFromStaffer(String stafferName) {
        for (CurrentControl control : currentControls) {
            if (control.getStafferInfo().equals(stafferName)) return Optional.of(control);
        }

        return Optional.empty();
    }

    @Override
    public Optional<CurrentControl> getControlFromPlayer(String playerName) {
        for (CurrentControl control : currentControls) {
            if (control.getPlayerInfo().equals(playerName)) return Optional.of(control);
        }

        return Optional.empty();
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
    public void removeCurrentControl(CurrentControl control) {
        currentControls.remove(control);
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
