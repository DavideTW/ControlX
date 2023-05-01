package me.davidetw.controlx.common.control;

import me.davidetw.controlx.common.control.objects.CurrentControl;

import java.util.List;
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

    default int finishCurrentControl(CurrentControl control){
        removeCurrentControl(control);
        return -1;
    }

    List<CurrentControl> getCurrentControls();

}
