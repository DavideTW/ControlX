package me.davidetw.controlx.bungee.utils.object;

public class Control {

    private final String staffer;
    private final String serverStaffer;
    private final String hacker;
    private final String serverHacker;
    private final String date;

    public Control(String staffer, String serverStaffer, String hacker, String serverHacker,String date) {
        this.staffer = staffer;
        this.serverStaffer = serverStaffer;
        this.hacker = hacker;
        this.serverHacker = serverHacker;
        this.date = date;
    }

    public String getStaffer() { return staffer; }

    public String getServerStaffer() {
        return serverStaffer;
    }

    public String getHacker() {
        return hacker;
    }

    public String getServerHacker() {
        return serverHacker;
    }

    public String getDate() { return date; }
}
