package me.davidetw.controlx.common.platform.proxy.control;

import me.davidetw.controlx.common.platform.proxy.control.objects.CurrentControl;
import me.davidetw.controlx.common.platform.proxy.control.objects.SavedControl;

import java.util.*;

public class BaseControlManager implements ControlManager {

    private final List<CurrentControl> currentControls;
    private final Map<Integer, SavedControl> savedControls; // TODO: Cache e load per 5m. Poi rimuovere

    public BaseControlManager() {
        currentControls = new ArrayList<>();
        savedControls = new HashMap<>();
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

    }
}
