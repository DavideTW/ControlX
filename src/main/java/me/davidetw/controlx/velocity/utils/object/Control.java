package me.davidetw.controlx.velocity.utils.object;

public class Control {

    private final String staffer;
    private final String serverStaffer;
    private final String hacker;
    private final String serverHacker;
    private final String date;
    private int id;

    public Control(String staffer, String serverStaffer, String hacker, String serverHacker, String date) {
        this.staffer = staffer;
        this.serverStaffer = serverStaffer;
        this.hacker = hacker;
        this.serverHacker = serverHacker;
        this.date = date;
    }

    public String getStaffer() { return staffer; }

    public String getServerStaffer() { return serverStaffer; }

    public String getHacker() { return hacker; }

    public String getServerHacker() {
        return serverHacker;
    }

    public String getDate() { return date; }

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }
}
