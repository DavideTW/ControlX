package me.davidetw.controlx.common.bukkit.gui.action;

public abstract class BaseAction implements Action {

    protected String value;
    private int slot;

    public BaseAction() {
        this("", -1);
    }

    protected BaseAction(String value, int slot) {
        this.value = value;
        this.slot = slot;
    }

    @Override
    public void setSlot(int slot) {
        this.slot = slot;
    }

    @Override
    public int getSlot() {
        return slot;
    }

    @Override
    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public final String getValue() {
        return value;
    }

}
