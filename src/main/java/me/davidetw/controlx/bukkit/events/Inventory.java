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

public class Inventory implements Listener {

    private final ControlXBukkit instance;
    private final FileManager fileManager;
    private final PluginMessage pluginMessage;

    public Inventory(ControlXBukkit instance) {
        this.instance = instance;
        this.fileManager = instance.getFileManager();
        this.pluginMessage = instance.getPluginMessage();
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent e){
        if (e.getView().getTitle().equals(Utils.color(fileManager.getGuiFileManager().getString("hacker.gui_name")))){
            e.setCancelled(true);
            ItemStack item = e.getCurrentItem();

            if (item == null || item.getType() == Material.AIR){
                return;
            }

            String itemConfig = getItemFromSlot(e);
            Player p = (Player) e.getWhoClicked();
            String name = p.getName();
            instance.getControlledClick().put(name,true);

            if (itemConfig != null){
                for(String actionType : fileManager.getGuiFileManager().getConfigurationSection("hacker.items." + itemConfig + ".actions").getKeys(false)){
                    String type = fileManager.getGuiFileManager().getString("hacker.items." + itemConfig + ".actions." + actionType + ".type");
                    String action = fileManager.getGuiFileManager().getString("hacker.items." + itemConfig + ".actions." + actionType + ".action");
                    if (type != null && !type.equals("")){
                        if (action != null && !action.equals("")){
                            e.getWhoClicked().closeInventory();
                            switch (type){
                                case "BROADCAST":
                                    instance.getServer().broadcastMessage(Utils.colorPrefix(action.replaceAll("%hacker%",name)));
                                    break;
                                case "BUNGEE_COMMAND":
                                    pluginMessage.sendBungeecord(p,"ControlXCommand",action.replaceAll("%hacker%",name));
                                    break;
                                case "MESSAGE":
                                    String stafferName = instance.getControlled().get(e.getWhoClicked().getName());
                                    if (stafferName != null){
                                        Player q = Bukkit.getPlayerExact(stafferName);
                                        if (q != null && q.isOnline()){
                                            q.sendMessage(Utils.colorPrefix(action.replaceAll("%hacker%",name)));
                                        }
                                    }
                                    break;
                                case "COMMAND":
                                    instance.getServer().dispatchCommand(instance.getServer().getConsoleSender(),action.replaceAll("%hacker%",name));
                                    break;
                            }
                        }
                    }
                }
            }

        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent e){
        if (e.getView().getTitle().equals(Utils.color(fileManager.getGuiFileManager().getString("hacker.gui_name")))){
            if (instance.getControlled().containsKey(e.getPlayer().getName())){
                if (!instance.getControlledClick().get(e.getPlayer().getName())){
                    new BukkitRunnable() {
                        @Override
                        public void run() {
                            Utils.createGui((Player) e.getPlayer(),"hacker",fileManager);
                        }
                    }.runTask(instance);
                }else{
                    instance.getControlledClick().remove(e.getPlayer().getName());
                }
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
