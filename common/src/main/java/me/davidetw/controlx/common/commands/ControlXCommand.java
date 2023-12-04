package me.davidetw.controlx.common.commands;

import me.davidetw.controlx.common.commands.arguments.CommandArgument;
import me.davidetw.controlx.common.permission.ControlXPermission;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;
import java.util.Optional;

public interface ControlXCommand {

    void onCommand(ControlXSender sender, String[] args);

    String getName();

    Optional<ControlXPermission> getPermission();

    default boolean hasPermission(ControlXSender sender) {
        return !getPermission().isPresent() || sender.hasPermission(getPermission().get());
    }

    List<String> getAliases();

    String getUsage();

    String getDescription();

    boolean isOnlyPlayer();

    List<ControlXCommand> getCommands();

    default Optional<ControlXCommand> getCommandByName(String commandName) {
        return getCommands()
                .stream()
                .filter(cmd -> cmd.getName().equals(commandName))
                .findFirst();
    }

    default boolean hasSubCommands() {
        return !getCommands().isEmpty();
    }

    List<CommandArgument> getArguments();

    default List<CommandArgument> getArguments(String[] args){
        return getArguments();
    }

    default boolean hasArguments() {
        return !getArguments(new String[0]).isEmpty();
    }

    List<String> handleTabComplete(ControlXSender sender, String[] args);

}
