package me.davidetw.controlx.common.commands.abstraction;

import me.davidetw.controlx.common.commands.abstraction.arguments.CommandArgument;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;
import java.util.Optional;

public interface ControlXCommand {

    void onCommand(ControlXSender sender, String[] args);

    String getName();

    Optional<String> getPermission();

    List<String> getAliases(); // TODO: Spostare solo nell'interface command e saparare i subcommand?

    String getUsage();

    String getDescription();

    boolean isOnlyPlayer();

    List<ControlXCommand> getSubCommands();

    default boolean hasSubCommands(){
        return !getSubCommands().isEmpty();
    }

    List<CommandArgument> getCommandArguments();

    default boolean hasArguments() {
        return !getCommandArguments().isEmpty();
    }

    //TODO: TabComplete get

}
