package me.davidetw.controlx.common.bukkit.gui.action;

public abstract class BaseGuiAction implements GuiAction {

    protected String value;
    private int slot;

    public BaseGuiAction() {
        this("", -1);
    }

    protected BaseGuiAction(String value, int slot) {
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
