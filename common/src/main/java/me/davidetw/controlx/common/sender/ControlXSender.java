package me.davidetw.controlx.common.sender;

import me.davidetw.controlx.common.permission.ControlXPermission;
import net.kyori.adventure.text.Component;

public interface ControlXSender {

    void sendMessage(Component message);

    default void sendMessage(String message) {
        sendMessage(Component.text(message));
    }

    boolean hasPermission(String permission);

    default boolean hasPermission(ControlXPermission permission) {
        return hasPermission(permission.getPermission());
    }

    String getName();

    boolean isConsole();

}
