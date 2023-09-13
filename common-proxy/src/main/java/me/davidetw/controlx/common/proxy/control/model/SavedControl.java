package me.davidetw.controlx.common.proxy.control.model;

import me.davidetw.controlx.common.control.model.ControlXPlayerInfo;
import me.davidetw.controlx.common.control.model.CurrentControl;

public final class SavedControl {

    private final ControlXPlayerInfo playerInfo; // Cosi sappiamo in che server stava il player e possiamo mostrarlo
    private final String stafferName;
    private final String startDate;
    private final String endDate;

    // TODO: Aggiungere durata calcolata da java

    public SavedControl(String stafferName, ControlXPlayerInfo playerName, String startDate, String endDate) {
        this.stafferName = stafferName;
        this.playerInfo = playerName;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public static SavedControl createFromCurrentControl(CurrentControl control, String endDate) {
        return new SavedControl(control.getStafferInfo().getPlayerName(), control.getPlayerInfo(), control.getStartDate(), endDate);
    }

    public String getStafferName() {
        return stafferName;
    }

    public ControlXPlayerInfo getPlayerInfo() {
        return playerInfo;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

}
