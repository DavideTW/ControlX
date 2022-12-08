package me.davidetw.controlx.common.commands.abstraction;

import java.util.Map;
import java.util.Optional;

public interface ControlXSubCommand {

    Optional<String> getPermission();

    String getDescription();

    boolean isOnlyPlayer();

    // TODO: Cambiare chiave String con Action di adventure
    Map<String, String> getActions();

    //TODO: TabComplete get

    // TODO: CommandArgument type String e Player? che checka se è on

}
