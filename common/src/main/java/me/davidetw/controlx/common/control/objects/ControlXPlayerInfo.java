package me.davidetw.controlx.common.control.objects;

public final class ControlXPlayerInfo {

    private final String playerName;
    private final String playerServer;

    public ControlXPlayerInfo(String playerName, String playerServer) {
        this.playerName = playerName;
        this.playerServer = playerServer;
    }

    public ControlXPlayerInfo(String playerName) {
        this(playerName, "");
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
