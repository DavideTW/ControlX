package me.davidetw.controlx.common.commands.abstraction;

import me.davidetw.controlx.common.commands.abstraction.arguments.CommandArgument;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ControlXCommand {

    void onCommand(ControlXSender sender, String[] args);

    String getName();

    Optional<String> getPermission();

    String getDescription();

    boolean isOnlyPlayer();

    // TODO: Cambiare chiave String con Action di adventure
    Map<String, String> getActions();

    List<ControlXCommand> getSubCommands();

    List<CommandArgument> getCommandArguments();

    //TODO: TabComplete get

}
