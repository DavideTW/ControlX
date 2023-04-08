package me.davidetw.controlx.common.bukkit.gui;

import me.davidetw.controlx.common.bukkit.gui.action.Action;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.Inventory;

import java.util.List;

public interface Gui {

    String getTitle();

    Inventory getInventory();

    default void open(HumanEntity entity) {
        entity.openInventory(getInventory());
    }

    List<Action> getActions(int slot);

}
