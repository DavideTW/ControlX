package me.davidetw.controlx.spigot.listener;

import me.davidetw.controlx.common.bukkit.config.BukkitConfig;
import me.davidetw.controlx.common.bukkit.gui.Gui;
import me.davidetw.controlx.common.bukkit.gui.GuiManager;
import me.davidetw.controlx.common.bukkit.listener.BukkitControlXListener;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.control.ControlManager;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;

import java.util.concurrent.TimeUnit;

public class InventoryListener extends BukkitControlXListener {

    private final BukkitControlXPlugin plugin;
    private final GuiManager guiManager;
    private final ControlManager controlManager;

    public InventoryListener(BukkitControlXPlugin plugin) {
        super(plugin.getJavaPlugin(), BukkitConfig.ENABLE_GUI);

        this.plugin = plugin;
        this.guiManager = plugin.getGuiManager();
        this.controlManager = plugin.getControlManager();
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        String title = event.getView().getTitle();
        if (!guiManager.isGuiTitle(title)) return;

        event.setCancelled(true);
        ItemStack item = event.getCurrentItem();
        if (item == null || item.getType() == Material.AIR) return;

        int slot = event.getSlot();

        Gui gui = guiManager.getGui();
        gui.getActions(slot).forEach(action -> action.accept(plugin, event.getWhoClicked()));
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent event) {
        String title = event.getView().getTitle();
        if (!guiManager.isGuiTitle(title)) return;

        HumanEntity player = event.getPlayer();
        String playerName = player.getName();

        if (!controlManager.isUnderControl(playerName)) return;

        // TODO: Capire come sapere se uno ha cliccato un item oppure no...
        plugin.getScheduler().later(() -> guiManager.openGui(player), 50, TimeUnit.MILLISECONDS);

    }

}
