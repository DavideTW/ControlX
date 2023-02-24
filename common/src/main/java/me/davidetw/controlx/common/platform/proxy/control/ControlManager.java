package me.davidetw.controlx.common.platform.proxy.control;

import me.davidetw.controlx.common.platform.proxy.control.objects.CurrentControl;

import java.util.Optional;

public interface ControlManager {

    default boolean isUnderControl(String playerName) {
        return getControlFromPlayer(playerName).isPresent();
    }

    default boolean isDoingControl(String stafferName) {
        return getControlFromStaffer(stafferName).isPresent();
    }

    Optional<CurrentControl> getControlFromStaffer(String stafferName);

    Optional<CurrentControl> getControlFromPlayer(String playerName);

    void addCurrentControl(String stafferName, String playerName);

    void removeCurrentControl(CurrentControl control);

    int finishCurrentControl(CurrentControl control);

}
