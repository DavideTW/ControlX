package me.davidetw.controlx.common.platform.proxy.commands;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.platform.proxy.commands.impl.FinishCommand;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;

public final class ProxyCommandManager extends CommandManager {

    private final ControlXBoostrap boostrap;

    public ProxyCommandManager(ControlXBoostrap boostrap) {
        this.boostrap = boostrap;
    }

    @Override
    public void loadCommands() {
        addCommands(
                new FinishCommand(boostrap)
        );
    }
    
}
