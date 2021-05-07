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
            chatMessage(e, p, qName,false);
        }else if (instance.getControlled().containsValue(p.getName())){

            String qName = Utils.getKeyFromValue(instance.getControlled(),p.getName());
            chatMessage(e, p, qName,true);
        }
    }

    private void chatMessage(AsyncPlayerChatEvent e, Player p, String qName,boolean isStaffer) {
        e.setCancelled(true);
        Player q = Bukkit.getPlayerExact(qName);

        Player hacker = (isStaffer) ? q : p;
        Player staffer = (isStaffer) ? p : q;

        if (q != null && q.isOnline()){
            String message = Language.CHAT_FORMAT.replaceAll("%message%",e.getMessage());

            if (!Language.CHAT_HIDE_NICK){
                message = message.replaceAll("%type%","").replaceAll("%name%",p.getName());
            }else{
                String prefix = getPrefix(p.getName());
                message = message.replaceAll("%type%",prefix).replaceAll("%name%","");
            }

            hacker.sendMessage(Utils.color(message));
            staffer.sendMessage(Utils.color(message));

            if (Language.CHAT_LOGGER){
                Bukkit.getConsoleSender().sendMessage(Utils.color(message));
            }
        }
    }

    private String getPrefix(String playerName){
        if (instance.getControlled().containsKey(playerName)){
            return Language.CHAT_HACKER_PREFIX;
        }
        return Language.CHAT_STAFFER_PREFIX;
    }
}
