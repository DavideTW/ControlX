package me.davidetw.controlx.common.bukkit.gui.action;

import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import org.bukkit.entity.HumanEntity;

import java.util.function.BiConsumer;

public interface GuiAction extends BiConsumer<BukkitControlXPlugin, HumanEntity> {

    int getSlot();

    void setSlot(int slot);

    String getType();

    void setValue(String type);

    String getValue();

}
