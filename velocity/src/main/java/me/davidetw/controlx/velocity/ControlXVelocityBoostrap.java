package me.davidetw.controlx.velocity;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;
import me.davidetw.controlx.common.plugin.description.ControlXPluginDescription;
import org.bstats.velocity.Metrics;

import java.io.File;
import java.nio.file.Path;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Logger;

@Plugin(id = "controlx",
        name = "ControlX-Velocity",
        version = "1.2.0", // TODO:
        description = "Simple plugin that allow your staff to control a suspicious player in total safety.",
        url = "https://docs.tw-project.it", // TODO:
        authors = {
                "DavideTW",
                "RobyFasa"
        }
)
public final class ControlXVelocityBoostrap implements ControlXBoostrap {

    @Inject
    private Logger logger;

    @Inject
    @DataDirectory
    private Path data;

    @Inject
    private ProxyServer proxy;

    private final Metrics.Factory metricsFactory;

    @Inject
    public ControlXVelocityBoostrap(Metrics.Factory metricsFactory) {
        this.metricsFactory = metricsFactory;
    }

    @Subscribe
    public void onEnable(ProxyInitializeEvent event) {
        new ControlXVelocityPlugin(this);
    }

    @Override
    public ControlXPluginDescription getDescription() {
        return null; // TODO:
    }

    @Override
    public File getBaseFolder() {
        return data.toFile();
    }

    @Override
    public Logger getLogger() {
        return logger;
    }

    @Override
    public boolean isPlayerOnline(String playerName) {
        return proxy.getPlayer(playerName).isPresent();
    }

    @Override
    public String getPlayerServerName(String playerName) {
        if (!isPlayerOnline(playerName))
            return "Error while finding this player's server."; // TODO: Vedere in base a dove viene usato se va bene

        // TODO: Riscrivere sto sbocco

        Player player = proxy.getPlayer(playerName).get();

        return player.getCurrentServer().get().getServerInfo().getName();
    }

    @Override
    public CompletableFuture<Boolean> isServerOnline(String serverName) {
        RegisteredServer server = proxy
                .getServer(serverName)
                .orElse(null);

        if (server == null) return CompletableFuture.completedFuture(false);

        return server.ping().thenApply(Objects::nonNull);
    }

    @Override
    public void sendPlayerToServer(String playerName, String playerServer) {
        // TODO: SEND PLAYER TO SERVER
    }

    @Override
    public void sendConsoleMessage(String... messages) { // TODO: Colors

    }

    @Override
    public void sendException(String message, Exception exception) {

    }

    public Metrics.Factory getMetricsFactory() {
        return metricsFactory;
    }

    public ProxyServer getProxy() {
        return proxy;
    }
}
