package me.davidetw.controlx.bukkit.events;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import me.davidetw.controlx.bukkit.file.FileManager;
import me.davidetw.controlx.bukkit.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

public class InventoryListener implements Listener {

    private final ControlXBukkit instance;
    private final FileManager fileManager;

    public InventoryListener(ControlXBukkit instance, FileManager fileManager) {
        this.instance = instance;
        this.fileManager = fileManager;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent e){
        if (e.getView().getTitle().equals(Utils.color(fileManager.getGuiFileManager().getString("hacker.gui_name")))){

            ItemStack item = e.getCurrentItem();

            if (item == null || item.getType() == Material.AIR){
                return;
            }

            String itemConfig = getItemFromSlot(e);
            String name = e.getWhoClicked().getName();
            instance.getControlledClick().put(name,true);
            if (itemConfig != null){
                String type = fileManager.getGuiFileManager().getString("hacker.items." + itemConfig + ".type");
                e.getWhoClicked().closeInventory();
                if (type != null && !type.equals("")){
                    String action = fileManager.getGuiFileManager().getString("hacker.items." + itemConfig + ".action");
                    switch (type){
                        case "BROADCAST":
                            instance.getServer().broadcastMessage(Utils.colorPrefix(action.replaceAll("%hacker%",name)));
                            break;
                        case "BUNGEE_COMMAND":
                            break;
                        case "MESSAGE":
                            String stafferName = instance.getControlled().get(e.getWhoClicked().getName());
                            if (stafferName != null){
                                Player p = Bukkit.getPlayerExact(stafferName);
                                if (p != null && p.isOnline()){
                                    p.sendMessage(Utils.colorPrefix(action.replaceAll("%hacker%",name)));
                                }
                            }
                            break;
                    }
                }
            }

        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent e){
        if (e.getView().getTitle().equals(Utils.color(fileManager.getGuiFileManager().getString("hacker.gui_name")))){
            if (!instance.getControlledClick().get(e.getPlayer().getName())){
                new BukkitRunnable() {
                    @Override
                    public void run() {
                        Utils.createGui((Player) e.getPlayer(),"hacker",fileManager);
                    }
                }.runTaskLater(instance, 1L);
            }else{
                instance.getControlledClick().remove(e.getPlayer().getName());
            }
        }
    }

    private String getItemFromSlot(InventoryClickEvent e){
        for(String s : fileManager.getGuiFileManager().getConfigurationSection("hacker.items").getKeys(false)){
            if (fileManager.getGuiFileManager().getInt("hacker.items." + s + ".slot") == e.getSlot()){
                return s;
            }
        }
        return null;
    }
}
