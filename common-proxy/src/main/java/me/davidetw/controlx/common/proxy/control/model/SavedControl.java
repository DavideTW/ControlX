package me.davidetw.controlx.common.proxy.control.model;

import me.davidetw.controlx.common.control.model.CurrentControl;

public final class SavedControl {

    private final String playerName;
    private final String stafferName;
    private final String startDate;
    private final String endDate;

    // TODO: Aggiungere durata calcolata da java

    public SavedControl(String stafferName, String playerName, String startDate, String endDate) {
        this.stafferName = stafferName;
        this.playerName = playerName;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public static SavedControl createFromCurrentControl(CurrentControl control, String endDate) {
        return new SavedControl(control.getStafferInfo().getPlayerName(), control.getPlayerInfo().getPlayerName(), control.getStartDate(), endDate);
    }

    public String getStafferName() {
        return stafferName;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

}
