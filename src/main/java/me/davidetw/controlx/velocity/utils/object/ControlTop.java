package me.davidetw.controlx.velocity.utils.object;

public class ControlTop implements Comparable<ControlTop>{

    private final String staffer;
    private final int nControlli;

    public ControlTop(String staffer, int nControlli) {
        this.staffer = staffer;
        this.nControlli = nControlli;
    }

    public String getStaffer() {
        return staffer;
    }

    public int getnControlli() {
        return nControlli;
    }

    @Override
    public int compareTo(ControlTop o) {
        return Integer.compare(nControlli, o.getnControlli());
    }
}
