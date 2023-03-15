package me.davidetw.controlx.common.bukkit.commands;

import me.davidetw.controlx.common.commands.abstraction.ControlXCommand;
import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.plugin.AbstractControlXPlugin;

import java.util.ArrayList;
import java.util.List;

public final class BukkitCommandManager extends CommandManager {

    public BukkitCommandManager(AbstractControlXPlugin plugin) {
        super(plugin);
    }

    @Override
    public List<ControlXCommand> getCommands() {
        return new ArrayList<>();
    }

}
