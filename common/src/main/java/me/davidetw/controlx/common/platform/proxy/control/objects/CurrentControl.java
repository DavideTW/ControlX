package me.davidetw.controlx.common.platform.proxy.control.objects;

public final class CurrentControl {

    private final ControlXPlayerInfo stafferInfo;
    private final ControlXPlayerInfo playerInfo;
    private final String startDate;

    public CurrentControl(ControlXPlayerInfo stafferInfo, ControlXPlayerInfo playerInfo, String startDate) {
        this.stafferInfo = stafferInfo;
        this.playerInfo = playerInfo;
        this.startDate = startDate;
    }

    public ControlXPlayerInfo getStafferInfo() {
        return stafferInfo;
    }

    public ControlXPlayerInfo getPlayerInfo() {
        return playerInfo;
    }

    public String getStartDate() {
        return startDate;
    }

}
