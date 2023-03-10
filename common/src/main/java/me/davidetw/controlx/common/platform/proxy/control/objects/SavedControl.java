package me.davidetw.controlx.common.platform.proxy.control.objects;

public final class SavedControl {

    private final String stafferName;
    private final String playerName;
    private final String startDate;
    private final String endDate;

    // TODO: Aggiungere durata, da db?? o calcolata da java?

    public SavedControl(String stafferName, String playerName, String startDate, String endDate) {
        this.stafferName = stafferName;
        this.playerName = playerName;
        this.startDate = startDate;
        this.endDate = endDate;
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
