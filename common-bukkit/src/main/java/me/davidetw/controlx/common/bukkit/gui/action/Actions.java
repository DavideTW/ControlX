package me.davidetw.controlx.common.bukkit.gui.action;

import me.davidetw.controlx.common.bukkit.gui.action.impl.BroadcastAction;
import me.davidetw.controlx.common.bukkit.gui.action.impl.BungeeCommandAction;
import me.davidetw.controlx.common.bukkit.gui.action.impl.CommandAction;
import me.davidetw.controlx.common.bukkit.gui.action.impl.MessageAction;

import java.util.function.Supplier;

public enum Actions {

    BROADCAST(BroadcastAction::new),
    BUNGEE_COMMAND(BungeeCommandAction::new),
    COMMAND(CommandAction::new),
    MESSAGE(MessageAction::new),

    ;

    public static final Actions[] ACTIONS = values();

    private final Supplier<Action> action;

    Actions(Supplier<Action> action) {
        this.action = action;
    }

    public Action getAction() {
        return action.get();
    }

}
