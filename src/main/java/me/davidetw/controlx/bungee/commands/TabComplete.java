package me.davidetw.controlx.bungee.commands;

import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.file.Language;
import me.davidetw.controlx.bungee.utils.ControlUtils;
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

    private final ControlUtils controlUtils;
    private final FileManager fileManager;
    private final ConfigurationProvider provider = ConfigurationProvider.getProvider(YamlConfiguration.class);

    public TabComplete(ControlUtils controlUtils, FileManager fileManager){
        this.controlUtils = controlUtils;
        this.fileManager = fileManager;
    }

    public Iterable<String> onTabComplete(CommandSender sender, String[] args) {
        List<String> suggestion = new ArrayList<>();
        if (sender instanceof ProxiedPlayer){

        }else{
            switch (args.length){
                case 0:
                    suggestion.add("reload");
                    suggestion.add("set");
                    suggestion.add("list");
                    if (Language.CONTROL_STAFFER_COUNT){
                        suggestion.add("top");
                    }
                    if (Language.SAVE_CONTROL){
                        suggestion.add("info");
                    }
                    break;
                case 1:
                    if (Language.CONTROL_STAFFER_COUNT && args[0].equalsIgnoreCase("top")){
                        suggestion.add("get");
                        suggestion.add("set");
                        suggestion.add("reset");
                        suggestion.add("delete");
                    }
                    if (Language.SAVE_CONTROL && args[0].equalsIgnoreCase("info")){
                        File playersFolder = new File("plugins/ControlX/users");
                        if (playersFolder.listFiles() != null){
                            for (File file : playersFolder.listFiles()){
                                suggestion.add(file.getName());
                            }
                        }
                    }
                    break;
                case 2:
                    if (Language.CONTROL_STAFFER_COUNT && args[0].equalsIgnoreCase("top")){
                        if (args[1].equalsIgnoreCase("get") || args[1].equalsIgnoreCase("set") || args[1].equalsIgnoreCase("reset")){
                            suggestion.addAll(fileManager.getCount().getSection("amount").getKeys());
                        }
                    }
                    if (Language.SAVE_CONTROL && args[0].equalsIgnoreCase("info")){
                        File playerData = new File("plugins/ControlX/users/" + args[1] + ".yml");
                        Configuration playerConfig = null;
                        try {
                            playerConfig = provider.load(playerData);
                        } catch (IOException e) {
                            ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsole("[ControlXBungee] Errore nel caricare il file " + args[1] + ".yml."));
                            e.printStackTrace();
                        }

                        for (int i = 1; i <= playerConfig.getSection("controls").getKeys().size() + 1; i++){
                            suggestion.add("" + i);
                        }
                    }
                    break;
                case 3:
                    if (Language.CONTROL_STAFFER_COUNT && args[0].equalsIgnoreCase("top") && args[1].equalsIgnoreCase("set")){
                        String nome = args[2];
                        if (fileManager.getCount().getSection("amount").getKeys().contains(nome)){
                            for (int i = 1; i <= fileManager.getCount().getInt("amount." + nome); i++){
                                suggestion.add("" + i);
                            }
                        }
                    }
                    break;
            }
        }
        return suggestion;
    }
}
