package me.davidetw.controlx.common.sender;

import net.kyori.adventure.text.Component;

public interface ControlXSenderFactory<T> {

    String getName();

    void sendMessage(T sender, Component message);

    default void sendMessage(T sender, String message) {
        sendMessage(sender, Component.text(message));
    }

    boolean hasPermission(T sender, String permission);

    boolean isConsole(T sender);

    T getSenderFromName(String name);

    default ControlXSender wrap(String senderName) {
        return new BaseControlXSender<>(this, getSenderFromName(senderName));
    }

}
