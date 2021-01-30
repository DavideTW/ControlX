package me.davidetw.controlx.bukkit.utils;

import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.file.Language;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Utils {

    public static String color(String s){ return ChatColor.translateAlternateColorCodes('&',s); }

    public static List<String> color(List<String> lore){ return lore.stream().map(Utils::color).collect(Collectors.toList()); }

    public static String colorPrefix(String s){
        return ChatColor.translateAlternateColorCodes('&', Language.PREFIX + s);
    }

    public static void createGui(Player p, String name, FileManager fileManager) {
        if (fileManager.getGuiFileManager().getString(name + ".gui_name") != null) {
            Inventory inv = Bukkit.getServer().createInventory(null, fileManager.getGuiFileManager().getInt(name + ".size"), Utils.color(fileManager.getGuiFileManager().getString(name + ".gui_name")));
            Set<String> items = fileManager.getGuiFileManager().getConfigurationSection(name + ".items").getKeys(false);
            for (String i : items) {
                ItemStack item = new ItemStack(Material.getMaterial(fileManager.getGuiFileManager().getString(name + ".items." + i + ".material")));
                if (fileManager.getGuiFileManager().getInt(name + ".items." + i + ".data") != 0){
                    item = new ItemStack(Material.getMaterial(fileManager.getGuiFileManager().getString(name + ".items." + i + ".material")),1,(short)fileManager.getGuiFileManager().getDouble(name + ".items." + i + ".data"));
                }
                ItemMeta meta = item.getItemMeta();
                if (fileManager.getGuiFileManager().getString(name + ".items." + i + ".display_name") != null) {
                    meta.setDisplayName(Utils.color(fileManager.getGuiFileManager().getString(name + ".items." + i + ".display_name")));
                }
                if (fileManager.getGuiFileManager().getStringList(name + ".items." + i + ".lore") != null){
                    List<String> itemL;
                    itemL = fileManager.getGuiFileManager().getStringList(name + ".items." + i + ".lore");
                    meta.setLore(Utils.color(itemL));
                }
                item.setItemMeta(meta);
                inv.setItem(fileManager.getGuiFileManager().getInt(name + ".items." + i + ".slot"), item);
            }
            p.openInventory(inv);
        }
    }

    public static String getKeyFromValue(Map<String,String> hm, String value) {
        for (String o : hm.keySet()) {
            if (hm.get(o).equals(value)) {
                return o;
            }
        }
        return null;
    }
}
