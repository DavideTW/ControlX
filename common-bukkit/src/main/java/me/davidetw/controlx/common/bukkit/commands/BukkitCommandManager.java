package me.davidetw.controlx.common.bukkit.commands;

import me.davidetw.controlx.common.bukkit.commands.impl.MainCommand;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.commands.abstraction.ControlXCommand;
import me.davidetw.controlx.common.commands.impl.manager.CommandManager;

import java.util.List;

public final class BukkitCommandManager extends CommandManager<BukkitControlXPlugin> {

    public BukkitCommandManager(BukkitControlXPlugin plugin) {
        super(plugin);
    }

    @Override
    public List<ControlXCommand> getCommands() {
        return List.of(
                new MainCommand(plugin)
        );
    }

}
