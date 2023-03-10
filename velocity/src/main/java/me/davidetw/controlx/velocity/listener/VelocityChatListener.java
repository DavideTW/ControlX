package me.davidetw.controlx.velocity.listener;

import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.command.CommandExecuteEvent;
import com.velocitypowered.api.proxy.Player;
import me.davidetw.controlx.common.platform.proxy.control.ControlManager;
import me.davidetw.controlx.common.platform.proxy.plugin.ProxyControlXPlugin;

import java.util.List;

public final class VelocityChatListener {

    private final ControlManager controlManager;

    public VelocityChatListener(ProxyControlXPlugin plugin) {
        this.controlManager = plugin.getControlManager();
    }

    @Subscribe
    public void onCommandExecute(CommandExecuteEvent event) {
        CommandSource source = event.getCommandSource();
        if (!(source instanceof Player)) return;

        Player player = (Player) source;
        String playerName = player.getUsername();

        if (!controlManager.isUnderControl(playerName)) return;

        // TODO:

        //if (!startWith(ProxyLanguage.COMMAND_WHITELIST, event.getCommand())) return;

        event.setResult(CommandExecuteEvent.CommandResult.denied());
        // player.sendMessage(ProxyLanguage.NOT_IN_CONTROL);
    }

    private boolean startWith(List<String> list, String s) {
        for (String string : list) {
            if (s.toLowerCase().startsWith(string.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

}
