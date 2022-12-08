package me.davidetw.controlx.common.commands.abstraction;

import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;

public interface ControlXCommand extends ControlXSubCommand {

    void onCommand(ControlXSender sender, String[] args);

    List<ControlXSubCommand> getSubCommands();
}
