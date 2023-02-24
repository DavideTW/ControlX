package me.davidetw.controlx.common.sender;

import net.kyori.adventure.text.Component;

public interface ControlXSender {

    void sendMessage(Component message);

    default void sendMessage(String message) {
        sendMessage(Component.text(message));
    }

    boolean hasPermission(String permission);

    String getName();

    boolean isConsole();

}
