package me.davidetw.controlx.common.commands.abstraction;

import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ControlXCommand {

    String getName();

    Optional<String> getPermission();

    String getDescription();

    boolean isOnlyPlayer();

    // TODO: Cambiare chiave String con Action di adventure
    Map<String, String> getActions();

    void onCommand(ControlXSender sender, String[] args);

    List<ControlXCommand> getSubCommands();

    //TODO: TabComplete get

    // TODO: CommandArgument type String e Player? che checka se è on

}
