package me.davidetw.controlx.common.commands.generic;

import java.util.Map;
import java.util.Optional;

public interface ControlXCommand {

    default boolean hasPermission(){
        return getPermission().isPresent();
    }

    Optional<String> getPermission();

    String getDescription();

    void onCommand(ControlXSender sender, String[] args);

    // TODO: Cambiare chiave String con Action di adventure
    Map<String, String> getActions();

    //TODO: SubCommands has get
    //TODO: TabComplete get

}
