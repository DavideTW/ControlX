package me.davidetw.controlx.velocity;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.PluginContainer;
import com.velocitypowered.api.plugin.PluginDescription;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.ServerConnection;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import me.davidetw.controlx.common.platform.proxy.plugin.bootstrap.ProxyControlXBootstrap;
import me.davidetw.controlx.common.plugin.description.ControlXPluginDescription;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bstats.velocity.Metrics;

import java.io.File;
import java.nio.file.Path;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Logger;

@Plugin(
        id = "controlx",
        name = "ControlX",
        version = "@version@",
        description = "Simple plugin that allow your staff to control a suspicious player in total safety.",
        url = "https://docs.tw-project.it", // TODO:
        authors = {
                "DavideTW",
                "RobyFasa"
        }
)
public final class ControlXVelocityBootstrap implements ProxyControlXBootstrap {

    @Inject
    private Logger logger;

    @Inject
    @DataDirectory
    private Path pluginPath;

    private final ProxyServer proxy;

    private final ControlXVelocityPlugin plugin;
    private PluginContainer pluginContainer;

    private final Metrics.Factory metricsFactory;

    @Inject
    public ControlXVelocityBootstrap(ProxyServer proxy, Metrics.Factory metricsFactory) {
        this.proxy = proxy;
        this.metricsFactory = metricsFactory;
        this.plugin = new ControlXVelocityPlugin(this);
    }

    @Subscribe
    public void onEnable(ProxyInitializeEvent event) {
        Optional<PluginContainer> controlx = getProxy().getPluginManager().getPlugin("controlx");
        controlx.ifPresent(container -> pluginContainer = container);

        plugin.load();
        plugin.enable();
    }

    @Subscribe
    public void onDisable(ProxyShutdownEvent event) {
        plugin.disable();
    }

    @Override
    public ControlXPluginDescription getControlXDescription() {
        if (pluginContainer == null) return null;

        PluginDescription description = pluginContainer.getDescription();
        String name = description.getName().isEmpty() ? "" : description.getName().get();
        String version = description.getVersion().isEmpty() ? "" : description.getVersion().get();

        return new ControlXPluginDescription(name, version);
    }

    @Override
    public File getBaseFolder() {
        return pluginPath.toFile();
    }

    @Override
    public Logger getLogger() {
        return logger;
    }

    @Override
    public void loadMetrics() {
        int pluginId = 16330;
        metricsFactory.make(this, pluginId);
    }

    @Override
    public String colorize(String message) {
        return message.replace("&", "§");
    }

    @Override
    public String strip(String message) {
        return message.replaceAll("§.", "");
    }

    @Override
    public boolean isPlayerOnline(String playerName) {
        return proxy.getPlayer(playerName).isPresent();
    }

    @Override
    public void executeCommand(String command) {
        ProxyServer proxy = getProxy();

        proxy.getCommandManager().executeImmediatelyAsync(proxy.getConsoleCommandSource(), command);
    }

    @Override
    public String getPlayerServerName(String playerName) {
        // TODO: al posto di questo inserire il server nel ControlXSender? ovviamente nella console non ritorna niente

        if (!isPlayerOnline(playerName))
            return "Error while finding this player's server."; // TODO: Vedere in base a dove viene usato se va bene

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
        isServerOnline(playerServer).thenAccept(status -> {
            if (!status) return;

            Optional<Player> playerOptional = proxy.getPlayer(playerName);
            if (playerOptional.isEmpty()) return;

            Player player = playerOptional.get();
            Optional<ServerConnection> serverOptional = player.getCurrentServer();
            if (serverOptional.isPresent() && serverOptional.get().getServerInfo().getName().equals(playerServer))
                return;

            player.createConnectionRequest(proxy.getServer(playerServer).get()).connect();
        });
    }

    @Override
    public void sendTitle(String playerName, String titleText, String subTitleText, int stay, int fadeIn, int fadeOut) {
        Optional<Player> optionalPlayer = getProxy().getPlayer(playerName);
        if (optionalPlayer.isEmpty()) return;

        Player player = optionalPlayer.get();

        Title title = Title.title(
                Component.text(titleText),
                Component.text(subTitleText),
                Title.Times.of(
                        Duration.of(stay / 20, ChronoUnit.SECONDS),
                        Duration.of(fadeIn / 20, ChronoUnit.SECONDS),
                        Duration.of(fadeOut / 20, ChronoUnit.SECONDS)
                )
        );

        player.showTitle(title);
    }

    @Override
    public void sendPluginMessage(String channel, String message, String serverName) {
        ByteArrayDataOutput buf = ByteStreams.newDataOutput();
        buf.writeUTF(message);

        MinecraftChannelIdentifier channelIdentifier = MinecraftChannelIdentifier.from(channel);

        getProxy().getServer(serverName).ifPresent(server -> server.sendPluginMessage(channelIdentifier, buf.toByteArray()));
    }

    @Override
    public void sendConsoleMessage(String... messages) {
        for (String message : messages) {
            Component component = Component.text(colorize(message));

            getProxy().sendMessage(component);
        }
    }

    public ProxyServer getProxy() {
        return proxy;
    }

}
