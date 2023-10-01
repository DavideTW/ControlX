package me.davidetw.controlx.common.bukkit.gui.action;

import me.davidetw.controlx.common.bukkit.gui.action.impl.*;
import me.davidetw.controlx.common.bukkit.gui.action.impl.BroadcastGuiAction;
import me.davidetw.controlx.common.bukkit.gui.action.impl.ProxyCommandGuiAction;

import java.util.function.Supplier;

public enum GuiActions {

    BROADCAST(BroadcastGuiAction::new),
    BUNGEE_COMMAND(ProxyCommandGuiAction::new),
    COMMAND(CommandGuiAction::new),
    MESSAGE(MessageGuiAction::new),

    ;

    public static final GuiActions[] ACTIONS = values();

    private final Supplier<GuiAction> action;

    GuiActions(Supplier<GuiAction> action) {
        this.action = action;
    }

    public GuiAction getAction() {
        return action.get();
    }

}
