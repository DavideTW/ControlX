package me.davidetw.controlx.common.bukkit.gui.impl;

import me.davidetw.controlx.common.bukkit.gui.Gui;
import me.davidetw.controlx.common.bukkit.gui.action.GuiAction;
import org.bukkit.inventory.Inventory;

import java.util.List;
import java.util.stream.Collectors;

public final class BaseGui implements Gui {

    private final String title;
    private final Inventory inventory;
    private final List<GuiAction> guiActions;

    public BaseGui(String title, Inventory inventory, List<GuiAction> guiActions) {
        this.title = title;
        this.inventory = inventory;
        this.guiActions = guiActions;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public List<GuiAction> getActions(int slot) {
        return guiActions.stream()
                .filter(action -> action.getSlot() == slot)
                .collect(Collectors.toList());
    }

}
