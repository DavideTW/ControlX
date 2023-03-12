package me.davidetw.controlx.velocity.listener;

import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.command.CommandExecuteEvent;
import com.velocitypowered.api.proxy.Player;
import me.davidetw.controlx.common.platform.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.platform.proxy.control.ControlManager;
import me.davidetw.controlx.common.platform.proxy.plugin.ProxyControlXPlugin;

import java.util.List;

import static net.kyori.adventure.text.Component.text;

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

        String command = "/" + event.getCommand();
        if (startWith(ProxyConfig.CONTROL_WHITELISTED_COMMANDS.getValue(), command)) return;

        event.setResult(CommandExecuteEvent.CommandResult.denied());
        player.sendMessage(text(ProxyLanguage.CANT_COMMAND_IN_CONTROL.getValue()));
    }

    private boolean startWith(List<String> list, String input) {
        for (String string : list) {
            if (input.toLowerCase().startsWith(string.toLowerCase())) {
                return true;
            }
        }

        return false;
    }

}
