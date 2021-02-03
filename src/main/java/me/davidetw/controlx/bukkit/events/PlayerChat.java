package me.davidetw.controlx.bukkit.events;

import me.davidetw.controlx.bukkit.ControlXBukkit;
import me.davidetw.controlx.bukkit.file.Language;
import me.davidetw.controlx.bukkit.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class PlayerChat implements Listener {

    private final ControlXBukkit instance;

    public PlayerChat(ControlXBukkit instance) {
        this.instance = instance;
    }

    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent e){
        Player p = e.getPlayer();
        if (instance.getControlled().containsKey(p.getName())){

            String qName = instance.getControlled().get(p.getName());
            chatMessage(e, p, qName);
        }else if (instance.getControlled().containsValue(p.getName())){

            String qName = Utils.getKeyFromValue(instance.getControlled(),p.getName());
            chatMessage(e, p, qName);
        }
    }

    private void chatMessage(AsyncPlayerChatEvent e, Player p, String qName) {
        e.setCancelled(true);
        Player q = Bukkit.getPlayerExact(qName);

        if (q != null && q.isOnline()){
            if (Language.CHAT_LOGGER){
                Bukkit.getConsoleSender().sendMessage(Utils.color(Language.CHAT_FORMAT.replaceAll("%name%",p.getName()).replaceAll("%message%",e.getMessage())));
            }
            q.sendMessage(Utils.color(Language.CHAT_FORMAT.replaceAll("%name%",p.getName()).replaceAll("%message%",e.getMessage())));
            p.sendMessage(Utils.color(Language.CHAT_FORMAT.replaceAll("%name%",p.getName()).replaceAll("%message%",e.getMessage())));
        }
    }
}
