package me.davidetw.controlx.bungee.events;

import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.utils.object.Control;
import net.md_5.bungee.BungeeCord;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.TabCompleteEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class TabCompleteListener implements Listener {

    private final ControlUtils controlUtils;
    private final FileManager fileManager;

    public TabCompleteListener(ControlUtils controlUtils, FileManager fileManager){
        this.controlUtils = controlUtils;
        this.fileManager = fileManager;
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
        if (e.getCursor().equalsIgnoreCase("/ControlX ")) {
            getHelpMain(e.getSuggestions(),p);
        }
        if (e.getCursor().equalsIgnoreCase("/ControlX top ")) {
            getHelpTop(e.getSuggestions(),p);
        }
        if (e.getCursor().equalsIgnoreCase("/ControlX top get ")) {
            if (p.hasPermission("ControlX.Top.Get")) {
                getHelpTop(e.getSuggestions());
            }
        }
        if (e.getCursor().equalsIgnoreCase("/ControlX top set ")) {
            if (p.hasPermission("ControlX.Top.Set")) {
                getHelpTop(e.getSuggestions());
            }
        }
        if (p.hasPermission("ControlX.Top.Set")) {
            List<String> list = getHelpTop();
            if (list.size() != 0){
                for (String s : list){
                    if (e.getCursor().equalsIgnoreCase("/ControlX top set " + s + " ")) {
                        e.getSuggestions().clear();
                        e.getSuggestions().add("<amount>");
                    }
                }
            }
        }
        if (e.getCursor().equalsIgnoreCase("/ControlX top reset ")) {
            if (p.hasPermission("ControlX.Top.Reset")) {
                getHelpTop(e.getSuggestions());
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

    private void getHelpMain(List<String> list,ProxiedPlayer p){
        list.clear();
        if(p.hasPermission("ControlX.Reload")){
            list.add("Reload");
        }
        if(p.hasPermission("ControlX.Set")){
            list.add("Set");
        }
        if(p.hasPermission("ControlX.Top")){
            list.add("Top");
        }
    }

    private void getHelpTop(List<String> list,ProxiedPlayer p){
        list.clear();
        if(p.hasPermission("ControlX.Top.Get")){
            list.add("get");
        }
        if(p.hasPermission("ControlX.Top.Set")){
            list.add("set");
        }
        if(p.hasPermission("ControlX.Top.Reset")){
            list.add("reset");
        }
        if(p.hasPermission("ControlX.Top.Delete")){
            list.add("delete");
        }
    }

    private void getHelpTop(List<String> list){
        list.clear();
        Collection<String> section = fileManager.getCount().getSection("amount").getKeys();
        if (section.size() != 0){
            list.addAll(section);
        }
    }

    private List<String> getHelpTop(){
        List<String> list = new ArrayList<>();
        Collection<String> section = fileManager.getCount().getSection("amount").getKeys();
        if (section.size() != 0){
            list.addAll(section);
        }
        return list;
    }

}
