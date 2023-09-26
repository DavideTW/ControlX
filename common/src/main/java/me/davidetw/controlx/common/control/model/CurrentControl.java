package me.davidetw.controlx.common.control.model;

public final class CurrentControl {

    private final ControlXPlayerInfo stafferInfo;
    private final ControlXPlayerInfo playerInfo;
    private final long startDate;

    public CurrentControl(ControlXPlayerInfo stafferInfo, ControlXPlayerInfo playerInfo) {
        this.stafferInfo = stafferInfo;
        this.playerInfo = playerInfo;
        this.startDate = System.currentTimeMillis();
    }

    public ControlXPlayerInfo getStafferInfo() {
        return stafferInfo;
    }

    public ControlXPlayerInfo getPlayerInfo() {
        return playerInfo;
    }

    public long getStartDate() {
        return startDate;
    }

}
