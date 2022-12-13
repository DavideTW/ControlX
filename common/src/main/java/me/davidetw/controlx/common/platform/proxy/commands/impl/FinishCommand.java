package me.davidetw.controlx.common.platform.proxy.commands.impl;

import me.davidetw.controlx.common.commands.abstraction.AbstractControlXCommand;
import me.davidetw.controlx.common.commands.abstraction.ControlXCommand;
import me.davidetw.controlx.common.commands.abstraction.arguments.CommandArgument;
import me.davidetw.controlx.common.commands.impl.arguments.OnlinePlayerCommandArgument;
import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FinishCommand extends AbstractControlXCommand {

    private final ControlXBoostrap boostrap;

    public FinishCommand(ControlXBoostrap boostrap) {
        super("finish", "bcontrolx.finish", "", false); // TODO:
        this.boostrap = boostrap;
    }

    @Override
    public void onCommand(ControlXSender sender, String[] args) {
        String playerName = args[0];


    }

    @Override
    public Map<String, String> getActions() {
        return new HashMap<>(); // TODO: Actions
    }

    @Override
    public List<ControlXCommand> getSubCommands() {
        return new ArrayList<>();
    }

    @Override
    public List<CommandArgument> getCommandArguments() {
        return List.of(
                new OnlinePlayerCommandArgument(boostrap, true, ProxyLanguage.PLAYER_NOT_ONLINE.getValue())
        );
    }
}
