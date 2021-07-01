package me.davidetw.controlx.bukkit.utils;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.file.Language;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.util.NumberConversions;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Utils {

    public static final Pattern pattern = Pattern.compile("#[a-fA-F0-9]{6}");

    public static String color(String s){
        if (ControlXBukkit.isNewVersion()){
            Matcher match = pattern.matcher(s);
            while(match.find()){
                String color = s.substring(match.start(), match.end());
                s = s.replace(color, ChatColor.of(color) + "");
                match = pattern.matcher(s);
            }
        }
        return ChatColor.translateAlternateColorCodes('&',s);
    }

    public static List<String> color(List<String> lore){ return lore.stream().map(Utils::color).collect(Collectors.toList()); }

    public static String colorPrefix(String s){
        return color(Language.PREFIX + s);
    }

    public static String colorPrefixInternal(String s){
        return color(Language.PREFIX_INTERNAL + s);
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
                String displayName = fileManager.getGuiFileManager().getString(name + ".items." + i + ".display_name");
                if (displayName != null) {
                    meta.setDisplayName(Utils.color(displayName));
                }
                List<String> itemL = fileManager.getGuiFileManager().getStringList(name + ".items." + i + ".lore");
                if (itemL != null){
                    meta.setLore(Utils.color(itemL));
                }
                boolean enchant = fileManager.getGuiFileManager().getBoolean(name + ".items." + i + ".enchant");
                if (enchant){
                    meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
                }
                item.setItemMeta(meta);
                if (enchant) {
                    item.addUnsafeEnchantment(Enchantment.DAMAGE_ALL, 1);
                }
                Object obj = fileManager.getGuiFileManager().get(name + ".items." + i + ".slot");
                if (obj instanceof Number){
                    inv.setItem(NumberConversions.toInt(obj), item);
                }else{
                    for(String s : fileManager.getGuiFileManager().getStringList(name + ".items." + i + ".slots")){
                        if (s.contains("-")){
                            String [] indexes = s.split("-");
                            for(int j = Integer.parseInt(indexes[0]); j <= Integer.parseInt(indexes[1]); j++){
                                inv.setItem(j,item);
                            }
                        }else{
                            inv.setItem(Integer.parseInt(s), item);
                        }
                    }
                }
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

    public static boolean isValidNumber(String s){
        try {
            Integer.parseInt(s);
        }catch(NumberFormatException e) {
            return false;
        }
        return true;
    }
}
