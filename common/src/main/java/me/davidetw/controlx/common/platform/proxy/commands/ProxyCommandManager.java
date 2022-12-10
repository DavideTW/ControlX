package me.davidetw.controlx.common.platform.proxy.commands;

import me.davidetw.controlx.common.commands.impl.manager.CommandManager;
import me.davidetw.controlx.common.platform.proxy.commands.impl.FinishCommand;

public class ProxyCommandManager extends CommandManager {

    @Override
    public void loadCommands() {
        commands.add(new FinishCommand());
    }
    
}
