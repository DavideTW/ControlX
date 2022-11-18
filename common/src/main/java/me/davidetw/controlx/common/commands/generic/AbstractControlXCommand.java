package me.davidetw.controlx.common.commands.generic;

import java.util.Map;
import java.util.Optional;

public abstract class AbstractControlXCommand implements ControlXCommand{

    private final String name;
    private final String permission;
    private final String description;
    private final Map<String, String> actions;

    public AbstractControlXCommand(String name, String description, Map<String, String> actions) {
        this(name, null, description, actions);
    }

    public AbstractControlXCommand(String name, String permission, String description, Map<String, String> actions) {
        this.name = name;
        this.permission = "bcontrolx." + permission; // TODO: Differenziare parte bungee
        this.description = description;
        this.actions = actions;
    }

    // TODO: Gestire automaticamente per tutti i comandi il check dei perms e del sender instanceof

    public abstract void onCommand(ControlXSender sender, String[] args);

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
}
