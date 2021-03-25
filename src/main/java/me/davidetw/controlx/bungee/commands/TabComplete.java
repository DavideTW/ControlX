package me.davidetw.controlx.bungee.commands;

import me.davidetw.controlx.bungee.ControlXBungee;
import me.davidetw.controlx.bungee.MySQL;
import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.Utils;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.config.Configuration;
import net.md_5.bungee.config.ConfigurationProvider;
import net.md_5.bungee.config.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TabComplete{

    private final ControlXBungee instance;
    private final FileManager fileManager;
    private final MySQL mySQL;

    private final ConfigurationProvider provider = ConfigurationProvider.getProvider(YamlConfiguration.class);

    public TabComplete(ControlXBungee instance){
        this.instance = instance;
        this.fileManager = instance.getFileManager();
        this.mySQL = instance.getMySQL();
    }

    public Iterable<String> onTabComplete(CommandSender sender, String[] args) {
        List<String> suggestion = new ArrayList<>();
        if (sender instanceof ProxiedPlayer){
            switch (args.length){
                case 1:
                    if (sender.hasPermission("BControlX.Reload")){
                        suggestion.add("reload");
                    }/*
                    if (sender.hasPermission("BControlX.Set")) {
                        suggestion.add("set");
                    }*/
                    if (sender.hasPermission("BControlX.List")){
                        suggestion.add("list");
                    }
                    if (Language.CONTROL_STAFFER_COUNT){
                        if (sender.hasPermission("BControlX.List")){
                            suggestion.add("top");
                        }
                    }
                    if (Language.SAVE_CONTROL){
                        if (sender.hasPermission("BControlX.Info")){
                            suggestion.add("info");
                        }
                    }
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[0].toLowerCase()));
                    break;
                case 2:
                    if (Language.CONTROL_STAFFER_COUNT && args[0].equalsIgnoreCase("top")){
                        if (sender.hasPermission("BControlX.Top.Get")){
                            suggestion.add("get");
                        }
                        if (sender.hasPermission("BControlX.Top.Set")){
                            suggestion.add("set");
                        }
                        if (sender.hasPermission("BControlX.Top.Reset")){
                            suggestion.add("reset");
                        }
                        if (sender.hasPermission("BControlX.Top.Delete")){
                            suggestion.add("reset");
                        }
                    }
                    if (Language.SAVE_CONTROL && args[0].equalsIgnoreCase("info")){
                        if (sender.hasPermission("BControlX.Info")){
                            getUsers(suggestion);
                        }
                    }
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
                    break;
                case 3:
                    if (Language.CONTROL_STAFFER_COUNT && args[0].equalsIgnoreCase("top")){
                        if ((args[1].equalsIgnoreCase("get") && sender.hasPermission("BControlX.Top.Get")) || (args[1].equalsIgnoreCase("set") && sender.hasPermission("BControlX.Top.Set")) || (args[1].equalsIgnoreCase("reset")&& sender.hasPermission("BControlX.Top.Reset"))){
                            if (Language.DBTYPE.equals("MySQL")){
                                ProxyServer.getInstance().getScheduler().runAsync(instance,() -> mySQL.getTopTab(suggestion));
                            }else{
                                suggestion.addAll(fileManager.getCount().getSection("amount").getKeys());
                            }
                        }
                    }
                    if (Language.SAVE_CONTROL && args[0].equalsIgnoreCase("info")){
                        if (sender.hasPermission("BControlX.Info.Inspect")){
                            getUsersInspect(suggestion,args);
                        }
                    }
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[2].toLowerCase()));
                    break;
                }
        }else{
            switch (args.length){
                case 1:
                    suggestion.add("reload");
                    //suggestion.add("set");
                    suggestion.add("list");
                    if (Language.CONTROL_STAFFER_COUNT){
                        suggestion.add("top");
                    }
                    if (Language.SAVE_CONTROL){
                        suggestion.add("info");
                    }
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[0].toLowerCase()));
                    break;
                case 2:
                    if (Language.CONTROL_STAFFER_COUNT && args[0].equalsIgnoreCase("top")){
                        suggestion.add("get");
                        suggestion.add("set");
                        suggestion.add("reset");
                        suggestion.add("delete");
                    }
                    if (Language.SAVE_CONTROL && args[0].equalsIgnoreCase("info")){
                        getUsers(suggestion);
                    }
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
                    break;
                case 3:
                    if (Language.CONTROL_STAFFER_COUNT && args[0].equalsIgnoreCase("top")){
                        if (args[1].equalsIgnoreCase("get") || args[1].equalsIgnoreCase("set") || args[1].equalsIgnoreCase("reset")){
                            if (Language.DBTYPE.equals("MySQL")){
                                ProxyServer.getInstance().getScheduler().runAsync(instance,() -> mySQL.getTopTab(suggestion));
                            }else{
                                suggestion.addAll(fileManager.getCount().getSection("amount").getKeys());
                            }
                        }
                    }
                    if (Language.SAVE_CONTROL && args[0].equalsIgnoreCase("info")){
                        getUsersInspect(suggestion,args);
                    }
                    suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[2].toLowerCase()));
                    break;
            }
        }
        return suggestion;
    }

    private void getUsers(List<String> suggestion){
        if (Language.DBTYPE.equals("MySQL")){
            ProxyServer.getInstance().getScheduler().runAsync(instance,() -> mySQL.getUsers(suggestion));
        }else{
            File playersFolder = new File("plugins/ControlX/users");
            if (playersFolder.listFiles() != null){
                for (File file : playersFolder.listFiles()){
                    suggestion.add(file.getName().replace(".yml",""));
                }
            }
        }
    }

    private void getUsersInspect(List<String> suggestion,String[] args){
        if (Language.DBTYPE.equals("MySQL")){
            ProxyServer.getInstance().getScheduler().runAsync(instance,() -> {
                if (mySQL.isPresent("ControlX_History",args[1])){
                    for (int i = 1; i <= mySQL.getLastIdWithName("ControlX_History",args[1]); i++){
                        suggestion.add("" + i);
                    }
                }
            });
        }else{
            File playerData = new File("plugins/ControlX/users/" + args[1].toUpperCase() + ".yml");
            Configuration playerConfig;
            if (playerData.exists()){

                try {
                    playerConfig = provider.load(playerData);
                } catch (IOException e) {
                    ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("Error while loading file " + args[1].toUpperCase() + ".yml."));
                    e.printStackTrace();
                    return;
                }

                for (int i = 1; i <= playerConfig.getSection("controls").getKeys().size(); i++){
                    suggestion.add("" + i);
                }
            }
        }
    }
}
