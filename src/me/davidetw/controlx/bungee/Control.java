package me.davidetw.controlx.bungee;

public class Control {

    private String staffer;
    private String serverStaffer;
    private String hacker;
    private String serverHacker;

    public Control(String staffer, String serverStaffer, String hacker, String serverHacker) {
        this.staffer = staffer;
        this.serverStaffer = serverStaffer;
        this.hacker = hacker;
        this.serverHacker = serverHacker;
    }

    public String getStaffer() {
        return staffer;
    }

    public String getServerStaffer() {
        return serverStaffer;
    }

    public String getHacker() {
        return hacker;
    }

    public String getServerHacker() {
        return serverHacker;
    }
}
