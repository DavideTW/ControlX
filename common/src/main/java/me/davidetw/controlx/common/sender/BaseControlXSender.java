package me.davidetw.controlx.common.sender;

import me.davidetw.controlx.common.permission.ControlXPermission;
import net.kyori.adventure.text.Component;

public final class BaseControlXSender<T> implements ControlXSender {

    private final ControlXSenderFactory<T> factory;
    private final T sender;

    private final String senderName;
    private final boolean isConsole;

    public BaseControlXSender(ControlXSenderFactory<T> factory, T sender) {
        this.factory = factory;
        this.sender = sender;
        this.senderName = factory.getName(sender);
        this.isConsole = factory.isConsole(sender);
    }

    @Override
    public String getName() {
        return senderName;
    }

    @Override
    public void sendMessage(Component message) {
        factory.sendMessage(sender, message);
    }

    @Override
    public boolean hasPermission(String permission) {
        return factory.hasPermission(sender, permission);
    }

    @Override
    public boolean isConsole() {
        return isConsole;
    }

}
