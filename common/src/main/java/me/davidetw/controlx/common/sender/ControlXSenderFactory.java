package me.davidetw.controlx.common.sender;

import net.kyori.adventure.text.Component;

import java.util.Optional;

public interface ControlXSenderFactory<T> {

    // TODO: Update: Aggiungere metodo per inviare a tutti i sender con predicato un emssaggio

    String getName(T sender);

    void sendMessage(T sender, Component message);

    default void sendMessage(T sender, String message) {
        sendMessage(sender, Component.text(message));
    }

    boolean hasPermission(T sender, String permission);

    boolean isConsole(T sender);

    Optional<? extends T> getSenderFromName(String name);

    default ControlXSender getSender(T sender) {
        return new BaseControlXSender<>(this, sender);
    }

    default Optional<ControlXSender> wrap(String senderName) {
        Optional<? extends T> senderFromName = getSenderFromName(senderName);
        return senderFromName.map(t -> new BaseControlXSender<>(this, t));
    }

    default void close() {}

}
