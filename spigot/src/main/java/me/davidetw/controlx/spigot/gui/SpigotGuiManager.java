package me.davidetw.controlx.spigot.gui;

import com.cryptomorin.xseries.XEnchantment;
import com.cryptomorin.xseries.XItemFlag;
import com.cryptomorin.xseries.XMaterial;
import me.davidetw.controlx.common.bukkit.config.BukkitConfig;
import me.davidetw.controlx.common.bukkit.gui.Gui;
import me.davidetw.controlx.common.bukkit.gui.GuiManager;
import me.davidetw.controlx.common.bukkit.gui.action.GuiAction;
import me.davidetw.controlx.common.bukkit.gui.action.GuiActions;
import me.davidetw.controlx.common.bukkit.gui.impl.BaseGui;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.config.FileManager;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.NumberConversions;

import java.io.File;
import java.io.IOException;
import java.util.*;

public final class SpigotGuiManager implements GuiManager {

    private final ControlXBootstrap bootstrap;
    private final FileManager fileManager;

    private final File guiFile;
    private Gui gui;

    private final Set<String> clickedPlayers;

    public SpigotGuiManager(BukkitControlXPlugin plugin) {
        this.bootstrap = plugin.getBoostrap();
        this.fileManager = plugin.getFileManager();

        this.guiFile = fileManager.getFileFromName("gui");
        this.clickedPlayers = new HashSet<>();
        reload();
    }

    @Override
    public void reload() {
        if (!BukkitConfig.ENABLE_GUI.getValue()) return;

        loadGui();
    }

    private void loadGui() {
        fileManager.createFile(guiFile);

        FileConfiguration config = new YamlConfiguration();
        try {
            config.load(guiFile);
        } catch (IOException | InvalidConfigurationException e) {
            bootstrap.sendException("Error while loading gui.yml file: ", e);
            return;
        }

        ConfigurationSection guiSection = config.getConfigurationSection("hacker");
        if (guiSection == null) return;

        String title = bootstrap.colorize(guiSection.getString("gui_name", ""));
        int size = guiSection.getInt("size");

        List<GuiAction> guiActions = new ArrayList<>();

        gui = new BaseGui(title, size, guiActions);
        Inventory inventory = gui.getInventory();

        ConfigurationSection itemsSection = guiSection.getConfigurationSection("items");
        if (itemsSection == null) return;

        for (String key : itemsSection.getKeys(false)) {
            ConfigurationSection itemSection = itemsSection.getConfigurationSection(key);
            int slot = itemSection.getInt("slot", 0);

            ItemStack stack = loadItem(itemSection);

            Object obj = itemSection.get("slot");
            if (obj instanceof Number) {
                inventory.setItem(NumberConversions.toInt(obj), stack);
            } else {
                for (String slotRange : itemSection.getStringList("slots")) {
                    if (!slotRange.contains("-")) {
                        inventory.setItem(Integer.parseInt(slotRange), stack);
                        continue;
                    }

                    String[] indexes = slotRange.split("-");
                    for (int j = Integer.parseInt(indexes[0]); j <= Integer.parseInt(indexes[1]); j++) {
                        inventory.setItem(j, stack);
                    }
                }
            }

            ConfigurationSection actionsSection = itemSection.getConfigurationSection("actions");
            if (actionsSection == null) continue;

            for (String actionName : actionsSection.getKeys(false)) {
                ConfigurationSection actionSection = actionsSection.getConfigurationSection(actionName);

                String type = actionSection.getString("type", "");
                String value = actionSection.getString("action", "");

                Optional<GuiAction> optionalAction = Arrays.stream(GuiActions.ACTIONS)
                        .map(GuiActions::getAction)
                        .filter(action -> action.getType().equals(type))
                        .findFirst();

                if (!optionalAction.isPresent()) {
                    String message = String.format("&cError while finding guiAction type '%s'. Path: %s", type, actionSection.getCurrentPath());

                    bootstrap.getPluginLogger().warning(message);
                    continue;
                }

                GuiAction guiAction = optionalAction.get();
                guiAction.setValue(bootstrap.colorize(value));
                guiAction.setSlot(slot);
                guiActions.add(guiAction);
            }

        }
    }

    @Override
    public void openGui(HumanEntity entity) {
        gui.open(entity);
    }

    @Override
    public Gui getGui() {
        return gui;
    }

    @Override
    public void addClickedPlayer(String player) {
        clickedPlayers.add(player);
    }

    @Override
    public void removeClickedPlayer(String player) {
        clickedPlayers.remove(player);
    }

    @Override
    public boolean hasClickedPlayer(String player) {
        return clickedPlayers.contains(player);
    }

    @Override
    public ItemStack loadItem(ConfigurationSection section) {
        String materialName = section.getString("material", "");
        int data = section.getInt("data");

        // XMaterial accepts both legacy (WOOL + data) and modern (LIME_WOOL) names on every version.
        Optional<XMaterial> material = XMaterial.matchXMaterial(data != 0 ? materialName + ':' + data : materialName);
        ItemStack item = material.map(XMaterial::parseItem).orElse(null);

        if (item == null) {
            bootstrap.getPluginLogger().warning(String.format("Error while finding material %1$s! Path: %2$s", materialName, section.getCurrentPath()));
            return new ItemStack(Material.AIR);
        }

        ItemMeta meta = item.getItemMeta();

        String displayName = section.getString("display_name");
        if (displayName != null) {
            meta.setDisplayName(bootstrap.colorize(displayName));
        }

        List<String> itemL = section.getStringList("lore");
        if (itemL != null) {
            meta.setLore(bootstrap.colorize(itemL));
        }

        int amount = section.getInt("amount");
        if (amount != 0) {
            item.setAmount(amount);
        }

        boolean enchant = section.getBoolean("enchant");
        if (enchant) {
            XItemFlag.HIDE_ENCHANTS.set(meta);
        }

        if (XItemFlag.HIDE_ADDITIONAL_TOOLTIP.isSupported()) {
            XItemFlag.HIDE_ADDITIONAL_TOOLTIP.set(meta);
        }
        item.setItemMeta(meta);
        if (enchant) {
            item.addUnsafeEnchantment(XEnchantment.SHARPNESS.get(), 1);
        }

        return item;
    }

}
