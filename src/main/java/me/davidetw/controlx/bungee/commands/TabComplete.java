package me.davidetw.controlx.bungee.commands;

import me.davidetw.controlx.bungee.file.Language;
import net.md_5.bungee.api.CommandSender;
import java.util.ArrayList;
import java.util.List;

public class TabComplete {

    public Iterable<String> onTabComplete(CommandSender sender, String[] args) {
        if (args.length == 1) {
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
        } else if (args.length == 2) {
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
                    suggestion.add("reset");
                }
            }
            suggestion.removeIf(s -> !s.toLowerCase().startsWith(args[1].toLowerCase()));
            return suggestion;
        }
        return new ArrayList<>();
    }
}
