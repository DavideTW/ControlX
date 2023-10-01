package me.davidetw.controlx.common.bukkit.permission;

import me.davidetw.controlx.common.permission.ControlXPermission;

public enum ControlXBukkitPermission implements ControlXPermission {

    COMMAND_HELP("help"),
    COMMAND_RELOAD("reload"),
    COMMAND_SET("set"),
    COMMAND_TP("tp"),
    COMMAND_REMOVE("remove"),

    // TODO: Aggiungere alla doc
    COMMAND_LIST("list"),

    UNIQUE_CHAT_BYPASS("unique-chat.bypass"),

    ;

    private final String permission;

    ControlXBukkitPermission(String permission) {
        this.permission = "controlx." + permission;
    }

    @Override
    public String getPermission() {
        return permission;
    }

}
