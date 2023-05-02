package me.davidetw.controlx.velocity.listener;

import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import me.davidetw.controlx.common.control.ControlManager;
import me.davidetw.controlx.common.platform.proxy.plugin.ProxyControlXPlugin;

public final class VelocityDisconnectListener {

    private final ControlManager controlManager;

    public VelocityDisconnectListener(ProxyControlXPlugin plugin) {
        this.controlManager = plugin.getControlManager();
    }

    @Subscribe
    public void onPlayerDisconnect(DisconnectEvent event) {
        String hackerName = event.getPlayer().getUsername();

        controlManager.getControlFromPlayer(hackerName).ifPresent(control -> {

            // Inviare messaggio di slog a staffer o broadcast
            // Eseguire comandi slog

            controlManager.finishCurrentControl(control);
        });
    }

}
