package me.davidetw.controlx.common.commands.abstraction;

import java.util.Optional;

public abstract class AbstractControlXCommand implements ControlXCommand {

    private final String name;
    private final String permission;
    private final String usage;
    private final String description;
    private final boolean onlyPlayer;

    public AbstractControlXCommand(String name, String usage, String description, boolean onlyPlayer) {
        this(name, null, usage, description, onlyPlayer);
    }

    public AbstractControlXCommand(String name, String description, boolean onlyPlayer) {
        this(name, null, "", description, onlyPlayer);
    }

    public AbstractControlXCommand(String name, String permission, String usage, String description, boolean onlyPlayer) {
        this.name = name;
        this.permission = "controlx." + permission; // TODO: Cambiare wiki ecc. I permessi saranno piccoli e solo con controlx.
        this.usage = "§d/" + name + " " + usage;
        this.description = "§e" + description;
        this.onlyPlayer = onlyPlayer;
    }

    @Override
    public String getUsage() {
        return usage;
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
}
