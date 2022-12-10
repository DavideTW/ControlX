package me.davidetw.controlx.common.commands.abstraction;

import java.util.Map;
import java.util.Optional;

public abstract class AbstractControlXCommand implements ControlXCommand {

    private final String name;
    private final String permission;
    private final String description;
    private final Map<String, String> actions;
    private final boolean onlyPlayer;

    public AbstractControlXCommand(String name, String description, Map<String, String> actions, boolean onlyPlayer) {
        this(name, null, description, actions, onlyPlayer);
    }

    public AbstractControlXCommand(String name, String permission, String description, Map<String, String> actions, boolean onlyPlayer) {
        this.name = name;
        this.permission = "bcontrolx." + permission; // TODO: Differenziare parte bungee
        this.description = description;
        this.actions = actions;
        this.onlyPlayer = onlyPlayer;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Optional<String> getPermission() {
        return Optional.ofNullable(permission);
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public Map<String, String> getActions() {
        return actions;
    }

    @Override
    public boolean isOnlyPlayer() {
        return onlyPlayer;
    }
}
