package me.davidetw.controlx.common.bukkit.gui;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public interface GuiManager {

    void reload();

    default boolean isGuiTitle(String title) {
        return getGui().getTitle().equals(title);
    }

    void openGui(HumanEntity entity);

    ItemStack loadItem(ConfigurationSection section);

    Gui getGui();

    void addClickedPlayer(String player);

    void removeClickedPlayer(String player);

    boolean hasClickedPlayer(String player);

}
