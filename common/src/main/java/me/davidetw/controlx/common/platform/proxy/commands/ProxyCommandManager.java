package me.davidetw.controlx.common.platform.proxy.commands;

import me.davidetw.controlx.common.commands.abstraction.ControlXCommand;
import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.platform.proxy.commands.impl.ControlCommand;
import me.davidetw.controlx.common.platform.proxy.commands.impl.FinishCommand;
import me.davidetw.controlx.common.platform.proxy.commands.impl.MainCommand;
import me.davidetw.controlx.common.platform.proxy.plugin.ProxyControlXPlugin;

import java.util.List;

public final class ProxyCommandManager extends CommandManager<ProxyControlXPlugin> {

    public ProxyCommandManager(ProxyControlXPlugin plugin) {
        super(plugin);
    }

    @Override
    public List<ControlXCommand> getCommands() {
        return List.of(
                new ControlCommand(plugin),
                new FinishCommand(plugin),
                new MainCommand(plugin)
        );
    }

}
