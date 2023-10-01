package me.davidetw.controlx.common.proxy.permission;

import me.davidetw.controlx.common.permission.ControlXPermission;

public enum ControlXProxyPermission implements ControlXPermission {

    COMMAND_HELP("help"),
    COMMAND_RELOAD("reload"),
    COMMAND_LIST("list"),
    COMMAND_CONTROL("control"),
    COMMAND_FINISH("finish"),

    COMMAND_TOP("top"),
    COMMAND_INFO_STAFF("command.staffinfo"), // TODO: Aggiungere alla doc
    COMMAND_INFO_PLAYER("command.playerinfo"),

    COMMAND_MIGRATE("command.migrate"),

    CONTROL_EXEMPT("control.exempt"),
    CONTROL_NOTIFY("control.notify"),
    FINISH_NOTIFY("finish.notify"),

    ;

    private final String permission;

    ControlXProxyPermission(String permission) {
        this.permission = "bcontrolx." + permission;
    }

    @Override
    public String getPermission() {
        return permission;
    }

}
