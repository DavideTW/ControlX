package me.davidetw.controlx.common.bukkit.gui.impl;

import me.davidetw.controlx.common.bukkit.gui.Gui;
import me.davidetw.controlx.common.bukkit.gui.action.Action;
import org.bukkit.inventory.Inventory;

import java.util.List;
import java.util.stream.Collectors;

public final class BaseGui implements Gui {

    private final String title;
    private final Inventory inventory;
    private final List<Action> actions;

    public BaseGui(String title, Inventory inventory) {
        this(title, inventory, List.of());
    }

    public BaseGui(String title, Inventory inventory, List<Action> actions) {
        this.title = title;
        this.inventory = inventory;
        this.actions = actions;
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
    public List<Action> getActions(int slot) {
        return actions.stream()
                .filter(action -> action.getSlot() == slot)
                .collect(Collectors.toList());
    }

}
