package me.davidetw.controlx.velocity.commands;

import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import me.davidetw.controlx.velocity.ControlXVelocity;
import me.davidetw.controlx.velocity.file.Language;

import java.util.ArrayList;
import java.util.List;

public class TabComplete {

    private final ControlXVelocity instance;

    public TabComplete(ControlXVelocity instance) {
        this.instance = instance;
    }

    public List<String> onTabComplete(CommandSource sender, String[] args) {
        switch (args.length) {
            case 1: {
                List<String> suggestion = new ArrayList<>();
                if (sender.hasPermission("BControlX.Reload")) {
                    suggestion.add("reload");
                }
                if (sender.hasPermission("BControlX.List")) {
                    suggestion.add("list");
                }
                if (Language.CONTROL_STAFFER_COUNT) {
                    if (sender.hasPermission("BControlX.List")) {
                        suggestion.add("top");
                    }
                }
                if (Language.SAVE_CONTROL) {
                    if (sender.hasPermission("BControlX.Info")) {
                        suggestion.add("info");
                    }
                }
                suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[0].toLowerCase()));
                return suggestion;
            }
            case 2: {
                List<String> suggestion = new ArrayList<>();
                if (Language.CONTROL_STAFFER_COUNT && args[0].equalsIgnoreCase("top")) {
                    if (sender.hasPermission("BControlX.Top.Get")) {
                        suggestion.add("get");
                    }
                    if (sender.hasPermission("BControlX.Top.Set")) {
                        suggestion.add("set");
                    }
                    if (sender.hasPermission("BControlX.Top.Reset")) {
                        suggestion.add("reset");
                    }
                    if (sender.hasPermission("BControlX.Top.Delete")) {
                        suggestion.add("delete");
                    }
                }
                if (sender.hasPermission("BControlX.Info") && args[0].equalsIgnoreCase("info")){
                    addOnlinePlayer(suggestion);
                }
                suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
                return suggestion;
            }
            case 3:
                List<String> suggestion = new ArrayList<>();
                if (Language.CONTROL_STAFFER_COUNT && args[0].equalsIgnoreCase("top")) {
                    if (sender.hasPermission("BControlX.Top.Get") && args[1].equalsIgnoreCase("get")) {
                        addOnlinePlayer(suggestion);
                    }
                    if (sender.hasPermission("BControlX.Top.Set") && args[1].equalsIgnoreCase("set")) {
                        addOnlinePlayer(suggestion);
                    }
                    if (sender.hasPermission("BControlX.Top.Reset") && args[1].equalsIgnoreCase("reset")) {
                        addOnlinePlayer(suggestion);
                    }
                }
                return suggestion;
        }
        return new ArrayList<>();
    }

    private void addOnlinePlayer(List<String> list){
       for(Player player : instance.getServer().getAllPlayers()){
            list.add(player.getUsername());
        }
    }
}
