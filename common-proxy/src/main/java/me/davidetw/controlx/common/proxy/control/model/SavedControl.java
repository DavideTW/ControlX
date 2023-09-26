package me.davidetw.controlx.common.proxy.control.model;

import me.davidetw.controlx.common.control.model.CurrentControl;

public final class SavedControl {

    private final String playerName;
    private final String stafferName;
    private final long startDate;
    private final long endDate;

    // TODO: Aggiungere durata calcolata da java

    public SavedControl(String stafferName, String playerName, long startDate, long endDate) {
        this.stafferName = stafferName;
        this.playerName = playerName;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public static SavedControl createFromCurrentControl(CurrentControl control) {
        return new SavedControl(control.getStafferInfo().getPlayerName(), control.getPlayerInfo().getPlayerName(), control.getStartDate(), System.currentTimeMillis());
    }

    public String getStafferName() {
        return stafferName;
    }

    public String getPlayerName() {
        return playerName;
    }

    public long getStartDate() {
        return startDate;
    }

    public long getEndDate() {
        return endDate;
    }

}
