package me.davidetw.controlx.common.proxy.commands;

import me.davidetw.controlx.common.proxy.commands.impl.ControlCommand;
import me.davidetw.controlx.common.commands.ControlXCommand;
import me.davidetw.controlx.common.commands.manager.CommandManager;
import me.davidetw.controlx.common.proxy.commands.impl.FinishCommand;
import me.davidetw.controlx.common.proxy.commands.impl.MainCommand;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;

import java.util.List;

public final class ProxyCommandManager extends CommandManager<ProxyControlXPlugin> {

    public ProxyCommandManager(ProxyControlXPlugin plugin) {
        super(plugin);
    }

    @Override
    public List<ControlXCommand> getCommands() {
        return List.of(
                new MainCommand(plugin),
                new ControlCommand(plugin),
                new FinishCommand(plugin)
        );
    }

}
