package me.davidetw.controlx.velocity.utils.object;

public class ControlDB {

    private String hacker;
    private String dateLast;
    private String dateFirst;
    private String staffer;

    public ControlDB(String hacker, String dateLast, String dateFirst, String staffer) {
        this.hacker = hacker;
        this.dateLast = dateLast;
        this.dateFirst = dateFirst;
        this.staffer = staffer;
    }

    public String getStaffer() {
        return staffer;
    }

    public String getHacker() {
        return hacker;
    }

    public String getDateLast() {
        return dateLast;
    }

    public String getDateFirst() {
        return dateFirst;
    }

    public void cancel(){
        this.hacker = null;
        this.dateFirst = null;
        this.dateLast = null;
    }
}
