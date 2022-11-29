package me.davidetw.controlx.common.commands.generic;

import java.util.Map;
import java.util.Optional;

public abstract class AbstractControlXCommand implements ControlXCommand {

    private final String permission;
    private final String description;
    private final Map<String, String> actions;

    public AbstractControlXCommand(String description, Map<String, String> actions) {
        this(null, description, actions);
    }

    public AbstractControlXCommand(String permission, String description, Map<String, String> actions) {
        this.permission = "bcontrolx." + permission; // TODO: Differenziare parte bungee
        this.description = description;
        this.actions = actions;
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
}
