package me.davidetw.controlx.bungee.listener;

import me.davidetw.controlx.common.proxy.control.ProxyControlManager;
import me.davidetw.controlx.bungee.ControlXBungeePlugin;
import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

public final class BungeeDisconnectListener implements Listener {

    private final ProxyControlManager controlManager;

    public BungeeDisconnectListener(ControlXBungeePlugin plugin) {
        this.controlManager = plugin.getControlManager();
    }

    @EventHandler
    public void onPlayerDisconnect(PlayerDisconnectEvent event) {
        controlManager.handleDisconnect(event.getPlayer().getName());
    }

}
