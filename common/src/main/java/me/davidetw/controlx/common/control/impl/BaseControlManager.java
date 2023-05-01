package me.davidetw.controlx.common.control.impl;

import me.davidetw.controlx.common.control.ControlManager;
import me.davidetw.controlx.common.control.objects.CurrentControl;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class BaseControlManager implements ControlManager {

    protected final List<CurrentControl> currentControls;
    protected final DateTimeFormatter timeFormatter;

    public BaseControlManager() {
        currentControls = new ArrayList<>();

        timeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
    }

    @Override
    public final Optional<CurrentControl> getControlFromStaffer(String stafferName) {
        return currentControls.stream()
                .filter(control -> control.getStafferInfo().equals(stafferName))
                .findFirst();
    }

    @Override
    public final Optional<CurrentControl> getControlFromPlayer(String playerName) {
        return currentControls.stream()
                .filter(control -> control.getPlayerInfo().equals(playerName))
                .findFirst();
    }

    @Override
    public final void removeCurrentControl(CurrentControl control) {
        currentControls.remove(control);
    }

    @Override
    public List<CurrentControl> getCurrentControls() {
        return new ArrayList<>(currentControls);
    }
}
