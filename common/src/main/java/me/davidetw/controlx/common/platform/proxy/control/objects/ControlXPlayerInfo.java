package me.davidetw.controlx.common.platform.proxy.control.objects;

public final class ControlXPlayerInfo {

    private final String playerName;
    private final String playerServer;

    public ControlXPlayerInfo(String playerName, String playerServer) {
        this.playerName = playerName;
        this.playerServer = playerServer;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getPlayerServer() {
        return playerServer;
    }

    public boolean equals(String playerName) {
        return this.playerName.equalsIgnoreCase(playerName);
    }

}
