package me.davidetw.controlx.common.bukkit.commands;

import me.davidetw.controlx.common.bukkit.commands.impl.MainCommand;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.commands.ControlXCommand;
import me.davidetw.controlx.common.commands.manager.CommandManager;

import java.util.ArrayList;
import java.util.List;

public final class BukkitCommandManager extends CommandManager<BukkitControlXPlugin> {

    public BukkitCommandManager(BukkitControlXPlugin plugin) {
        super(plugin);
    }

    @Override
    public List<ControlXCommand> getCommands() {
        List<ControlXCommand> commands = new ArrayList<>();

        commands.add(new MainCommand(plugin));

        return commands;
    }

}
