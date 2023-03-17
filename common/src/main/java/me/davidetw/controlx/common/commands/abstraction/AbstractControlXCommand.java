package me.davidetw.controlx.common.commands.abstraction;

import me.davidetw.controlx.common.commands.abstraction.arguments.CommandArgument;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class AbstractControlXCommand implements ControlXCommand {

    private final String name;
    private final String permission;
    private final List<String> aliases;
    private final String usage;
    private final String description;
    private final boolean onlyPlayer;

    public AbstractControlXCommand(String name, String usage, String description, boolean onlyPlayer) {
        this(name, null, usage, description, onlyPlayer, new ArrayList<>());
    }

    public AbstractControlXCommand(String name, String description, boolean onlyPlayer) {
        this(name, null, "", description, onlyPlayer, new ArrayList<>());
    }

    public AbstractControlXCommand(String name, String permission, String usage, String description, boolean onlyPlayer) {
        this(name, permission, usage, description, onlyPlayer, new ArrayList<>());
    }

    public AbstractControlXCommand(String name, String permission, String usage, String description, boolean onlyPlayer, List<String> aliases) {
        this.name = name;
        this.permission = (permission != null ? "controlx." + permission : null); // TODO: Cambiare wiki ecc. I permessi saranno piccoli e solo con controlx.
        this.usage = "§d/" + name + (usage.isEmpty() ? "" : " " + usage);
        this.description = "§e" + description;
        this.onlyPlayer = onlyPlayer;
        this.aliases = aliases;
    }

    @Override
    public final String getUsage() {
        return usage;
    }

    @Override
    public List<String> getAliases() {
        return aliases;
    }

    @Override
    public final String getName() {
        return name;
    }

    @Override
    public final Optional<String> getPermission() {
        return Optional.ofNullable(permission);
    }

    @Override
    public final String getDescription() {
        return description;
    }

    @Override
    public final boolean isOnlyPlayer() {
        return onlyPlayer;
    }

    @Override
    public List<ControlXCommand> getSubCommands() {
        return new ArrayList<>();
    }

    @Override
    public List<CommandArgument> getCommandArguments() {
        return new ArrayList<>();
    }

}
