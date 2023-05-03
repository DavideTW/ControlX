package me.davidetw.controlx.velocity.listener;

import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import me.davidetw.controlx.common.platform.proxy.control.ProxyControlManager;
import me.davidetw.controlx.velocity.ControlXVelocityPlugin;

public final class VelocityDisconnectListener {

    private final ProxyControlManager controlManager;

    public VelocityDisconnectListener(ControlXVelocityPlugin plugin) {
        this.controlManager = plugin.getControlManager();
    }

    @Subscribe
    public void onPlayerDisconnect(DisconnectEvent event) {
        String hackerName = event.getPlayer().getUsername();

        controlManager.handleDisconnect(hackerName);
    }

}
