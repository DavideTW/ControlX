package me.davidetw.controlx.bungee.events;

import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.utils.object.Control;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.TabCompleteEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

import java.util.List;

public class TabCompleteListener implements Listener {

    private final ControlUtils controlUtils;

    public TabCompleteListener(ControlUtils controlUtils){
        this.controlUtils = controlUtils;
    }

    @EventHandler
    public void onTabComplete(TabCompleteEvent e){
        ProxiedPlayer p = (ProxiedPlayer)e.getSender();
        if (e.getCursor().equalsIgnoreCase("/Control ")) {
            if (p.hasPermission("ControlX.Control")) {
                getControllable(e.getSuggestions());
            }
        }
        if (e.getCursor().equalsIgnoreCase("/Finish ")) {
            if (p.hasPermission("ControlX.Finish")){
                getFinishable(e.getSuggestions());
            }
        }
    }

    private void getControllable(List<String> list){
        list.clear();
        for(ProxiedPlayer p : BungeeCord.getInstance().getPlayers()){
            if (!p.hasPermission("ControlX.Control.Exempt")){
                list.add(p.getName());
            }
        }
    }

    private void getFinishable(List<String> list){
        list.clear();
        for(Control c : controlUtils.getControl()){
            list.add(c.getHacker());
        }
    }
}
