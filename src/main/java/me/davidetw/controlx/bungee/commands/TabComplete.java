package me.davidetw.controlx.bungee.commands;

import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.ControlUtils;
import me.davidetw.controlx.bungee.utils.Utils;
import me.davidetw.controlx.bungee.utils.object.Control;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class TabComplete{

    private final ControlUtils controlUtils;
    private final FileManager fileManager;
    private final ConfigurationProvider provider = ConfigurationProvider.getProvider(YamlConfiguration.class);

    public TabComplete(ControlUtils controlUtils, FileManager fileManager){
        this.controlUtils = controlUtils;
        this.fileManager = fileManager;
    }

    public Iterable<String> onTabComplete(CommandSender sender, String[] args){
        return new ArrayList<>();
        //TODO: TabCompleter on BungeeCord
        /*if (sender instanceof ProxiedPlayer){

            ProxiedPlayer p = (ProxiedPlayer)sender;

            if (e.getCursor().equalsIgnoreCase("/Control ")) {
                p.sendMessage("Cleared by " + e.getCursor());
                if (p.hasPermission("BControlX.Control")) {
                    getControllable(suggestion);
                }
            }
            if (e.getCursor().equalsIgnoreCase("/Finish ")) {
                p.sendMessage("Cleared by " + e.getCursor());
                suggestion.clear();
                if (p.hasPermission("BControlX.Finish")){
                    getFinishable(suggestion);
                }
            }
            if (e.getCursor().equalsIgnoreCase("/BControlX ")) {
                p.sendMessage("Cleared by " + e.getCursor());
                suggestion.clear();
                getHelpMain(suggestion,p);
            }
            if (Language.SAVE_CONTROL){
                if (e.getCursor().equalsIgnoreCase("/BControlX info ")) {
                    p.sendMessage("Cleared by " + e.getCursor());
                    suggestion.clear();
                    getInfo(suggestion);
                }
            }
            if (Language.SAVE_CONTROL){
                if (p.hasPermission("BControlX.Info.Inspect")){
                    List<String> list = getInfo();
                    if (list != null && list.size() != 0){
                        for (String s : list){
                            if (e.getCursor().equalsIgnoreCase("/BControlX info " + s + " ")){
                                File file = new File("plugins/ControlX/users/" + s.toUpperCase() + ".yml");
                                Configuration playerConfig;
                                try {
                                    playerConfig = provider.load(file);
                                } catch (IOException ex) {
                                    ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel caricare il file " + file.getName() + "."));
                                    ex.printStackTrace();
                                    return;
                                }

                                p.sendMessage("Cleared by " + e.getCursor());
                                suggestion.clear();

                                for (int i = 1; i <= playerConfig.getSection("controls").getKeys().size(); i++){
                                    suggestion.add("" + i);
                                }
                            }
                        }
                    }
                }
            }
            if (Language.CONTROL_STAFFER_COUNT){
                if (e.getCursor().equalsIgnoreCase("/BControlX top ")) {
                    p.sendMessage("Cleared by " + e.getCursor());
                    suggestion.clear();
                    getHelpTop(suggestion,p);
                }
                if (e.getCursor().equalsIgnoreCase("/BControlX top get ")) {
                    p.sendMessage("Cleared by " + e.getCursor());
                    suggestion.clear();
                    if (p.hasPermission("BControlX.Top.Get")) {
                        getAmount(suggestion);
                    }
                }
                if (e.getCursor().equalsIgnoreCase("/BControlX top set ")) {
                    p.sendMessage("Cleared by " + e.getCursor());
                    suggestion.clear();
                    if (p.hasPermission("BControlX.Top.Set")) {
                        getAmount(suggestion);
                    }
                }
                if (p.hasPermission("BControlX.Top.Set")) {
                    List<String> list = getAmount();
                    if (list.size() != 0){
                        for (String s : list){
                            if (e.getCursor().equalsIgnoreCase("/BControlX top set " + s + " ")) {
                                suggestion.add("<amount>");
                            }
                        }
                    }
                }
                if (e.getCursor().equalsIgnoreCase("/BControlX top reset ")) {
                    p.sendMessage("Cleared by " + e.getCursor());
                    suggestion.clear();
                    if (p.hasPermission("BControlX.Top.Reset")) {
                        getAmount(e.getSuggestions());
                    }
                }
            }
        }else{
            if (e.getCursor().equalsIgnoreCase("/Control ")) {
                suggestion.clear();
                getControllable(suggestion);
            }
            if (e.getCursor().equalsIgnoreCase("/Finish ")) {
                suggestion.clear();
                getFinishable(suggestion);
            }
            if (e.getCursor().equalsIgnoreCase("/BControlX ")) {
                suggestion.clear();
                getHelpMain(suggestion);
            }
            if (Language.SAVE_CONTROL){
                if (e.getCursor().equalsIgnoreCase("/BControlX info ")) {
                    suggestion.clear();
                    getInfo(suggestion);
                }
            }
            if (Language.SAVE_CONTROL){
                List<String> list = getInfo();
                if (list != null && list.size() != 0){
                    for (String s : list){
                        if (e.getCursor().equalsIgnoreCase("/BControlX info " + s + " ")){
                            File file = new File("plugins/ControlX/users/" + s.toUpperCase() + ".yml");
                            Configuration playerConfig;
                            try {
                                playerConfig = provider.load(file);
                            } catch (IOException ex) {
                                ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel caricare il file " + file.getName() + "."));
                                ex.printStackTrace();
                                return;
                            }

                            suggestion.clear();

                            for (int i = 1; i <= playerConfig.getSection("controls").getKeys().size(); i++){
                                suggestion.add("" + i);
                            }
                        }
                    }
                }
            }
            if (Language.CONTROL_STAFFER_COUNT) {
                if (e.getCursor().equalsIgnoreCase("/BControlX top ")) {
                    suggestion.clear();
                    getHelpTop(suggestion);
                }
                if (e.getCursor().equalsIgnoreCase("/BControlX top get ")) {
                    suggestion.clear();
                    getAmount(suggestion);
                }
                if (e.getCursor().equalsIgnoreCase("/BControlX top set ")) {
                    suggestion.clear();
                    getAmount(suggestion);
                }
                List<String> list = getAmount();
                if (list.size() != 0) {
                    for (String s : list) {
                        if (e.getCursor().equalsIgnoreCase("/BControlX top set " + s + " ")) {
                            suggestion.add("<amount>");
                        }
                    }
                }
                if (e.getCursor().equalsIgnoreCase("/BControlX top reset ")) {
                    suggestion.clear();
                    getAmount(e.getSuggestions());
                }
            }
        }
        */
    }

    private void getInfo(List<String> list) {
        File folder = new File("plugins/ControlX/users");
        for(File file : folder.listFiles()){
            Configuration playerConfig;
            try {
                playerConfig = provider.load(file);
            } catch (IOException e) {
                ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel caricare il file " + file.getName() + "."));
                e.printStackTrace();
                return;
            }

            String name = playerConfig.getString("name");
            list.add(name);
        }
    }

    private List<String> getInfo() {
        List<String> list = new ArrayList<>();
        File folder = new File("plugins/ControlX/users");
        for(File file : folder.listFiles()){
            Configuration playerConfig;
            try {
                playerConfig = provider.load(file);
            } catch (IOException e) {
                ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel caricare il file " + file.getName() + "."));
                e.printStackTrace();
                return null;
            }

            String name = playerConfig.getString("name");
            list.add(name);
        }
        return list;
    }

    private void getControllable(List<String> list){
        for(ProxiedPlayer p : ProxyServer.getInstance().getPlayers()){
            if (!p.hasPermission("BControlX.Control.Exempt")){
                list.add(p.getName());
            }
        }
    }

    private void getFinishable(List<String> list){
        for(Control c : controlUtils.getControl()){
            list.add(c.getHacker());
        }
    }

    private void getHelpMain(List<String> list,ProxiedPlayer p){
        if(p.hasPermission("BControlX.Reload")){
            list.add("Reload");
        }
        if(p.hasPermission("BControlX.Set")){
            list.add("Set");
        }
        if(p.hasPermission("BControlX.List")){
            list.add("List");
        }
        if (Language.CONTROL_STAFFER_COUNT){
            if(p.hasPermission("BControlX.Top")){
                list.add("Top");
            }
        }
        if(p.hasPermission("BControlX.Info")){
            list.add("Info");
        }
    }

    private void getHelpMain(List<String> list){
        list.add("Reload");
        list.add("Set");
        list.add("List");
        if (Language.CONTROL_STAFFER_COUNT){
            list.add("Top");
        }
        list.add("Info");
    }

    private void getHelpTop(List<String> list,ProxiedPlayer p){
        if(p.hasPermission("BControlX.Top.Get")){
            list.add("get");
        }
        if(p.hasPermission("BControlX.Top.Set")){
            list.add("set");
        }
        if(p.hasPermission("BControlX.Top.Reset")){
            list.add("reset");
        }
        if(p.hasPermission("BControlX.Top.Delete")){
            list.add("delete");
        }
    }

    private void getHelpTop(List<String> list){
        list.add("get");
        list.add("set");
        list.add("reset");
        list.add("delete");
    }

    private void getAmount(List<String> list){
        Collection<String> section = fileManager.getCount().getSection("amount").getKeys();
        if (section.size() != 0){
            list.addAll(section);
        }
    }

    private List<String> getAmount(){
        List<String> list = new ArrayList<>();
        Collection<String> section = fileManager.getCount().getSection("amount").getKeys();
        if (section.size() != 0){
            list.addAll(section);
        }
        return list;
    }
}
