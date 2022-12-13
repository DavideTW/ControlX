package me.davidetw.controlx.common.commands.abstraction;

import java.util.Optional;

public abstract class AbstractControlXCommand implements ControlXCommand {

    private final String name;
    private final String permission;
    private final String description;
    private final boolean onlyPlayer;

    public AbstractControlXCommand(String name, String description, boolean onlyPlayer) {
        this(name, null, description, onlyPlayer);
    }

    public AbstractControlXCommand(String name, String permission, String description, boolean onlyPlayer) {
        this.name = name;
        this.permission = "bcontrolx." + permission; // TODO: Differenziare parte bungee
        this.description = description;
        this.onlyPlayer = onlyPlayer;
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
