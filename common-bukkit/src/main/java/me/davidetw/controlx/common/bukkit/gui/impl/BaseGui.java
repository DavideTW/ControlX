package me.davidetw.controlx.common.bukkit.gui.impl;

import me.davidetw.controlx.common.bukkit.gui.Gui;
import me.davidetw.controlx.common.bukkit.gui.action.GuiAction;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;

import java.util.List;
import java.util.stream.Collectors;

public final class BaseGui implements Gui {

    private final Inventory inventory;
    private final List<GuiAction> guiActions;

    public BaseGui(String title, int size, List<GuiAction> guiActions) {
        this.inventory = Bukkit.createInventory(this, size, title);
        this.guiActions = guiActions;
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
