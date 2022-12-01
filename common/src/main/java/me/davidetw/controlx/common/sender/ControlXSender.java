package me.davidetw.controlx.common.sender;

public interface ControlXSender {

    void sendMessage(String message);

    boolean hasPermission(String permission);

    boolean isConsole();
}
