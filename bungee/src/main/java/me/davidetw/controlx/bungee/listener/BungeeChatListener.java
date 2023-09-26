package me.davidetw.controlx.bungee.listener;

import me.davidetw.controlx.bungee.ControlXBungeePlugin;
import me.davidetw.controlx.common.control.ControlManager;
import me.davidetw.controlx.common.plugin.ControlXPlugin;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.config.ProxyLanguage;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.Connection;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ChatEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

import java.util.List;

public final class BungeeChatListener implements Listener {

    private final ControlManager controlManager;

    public BungeeChatListener(ControlXPlugin plugin) {
        this.controlManager = plugin.getControlManager();
    }

    @EventHandler
    public void onCommandExecute(ChatEvent event) {
        if (!event.isCommand()) return;

        Connection source = event.getSender();
        if (!(source instanceof ProxiedPlayer)) return;

        ProxiedPlayer player = (ProxiedPlayer) source;
        String playerName = player.getName();

        if (!controlManager.isUnderControl(playerName)) return;

        String command = "/" + event.getMessage();
        if (startWith(ProxyConfig.CONTROL_WHITELISTED_COMMANDS.getValue(), command)) return;

        event.setCancelled(true);
        player.sendMessage(TextComponent.fromLegacyText(ProxyLanguage.CANT_COMMAND_IN_CONTROL.getValue()));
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
