package me.davidetw.controlx.bungee;

import me.davidetw.controlx.common.plugin.description.ControlXPluginDescription;
import me.davidetw.controlx.common.proxy.plugin.bootstrap.ProxyControlXBootstrap;
import net.byteflux.libby.BungeeLibraryManager;
import net.byteflux.libby.Library;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.Title;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.plugin.Plugin;
import net.md_5.bungee.api.plugin.PluginDescription;
import org.bstats.bungeecord.Metrics;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Logger;

public final class ControlXBungeeBootstrap extends Plugin implements ProxyControlXBootstrap {

    private ProxyServer proxy;
    private Logger logger;
    private ControlXBungeePlugin plugin;

    @Override
    public void onLoad() {
        this.proxy = ProxyServer.getInstance();
        this.logger = super.getLogger();
        this.plugin = new ControlXBungeePlugin(this);

        loadLibrary();

        plugin.load();
    }

    private void loadLibrary() {
        BungeeLibraryManager libraryManager = new BungeeLibraryManager(this);

        Library mysql = Library.builder()
                .groupId("mysql")
                .artifactId("mysql-connector-java")
                .version("8.0.13")
                //.relocate("mysql", "me{}davidetw{}controlx{}velocity{}lib{}mysql")
                .build();

        Library hikari = Library.builder()
                .groupId("com{}zaxxer")
                .artifactId("HikariCP")
                .version("4.0.3")
                //.relocate("com{}zaxxer","me{}davidetw{}controlx{}velocity{}lib{}hikari")
                .build();

        libraryManager.addMavenCentral();
        libraryManager.loadLibrary(mysql);
        libraryManager.loadLibrary(hikari);
    }

    @Override
    public void onEnable() {
        plugin.enable();
    }

    @Override
    public void onDisable() {
        plugin.disable();
    }

    @Override
    public ControlXPluginDescription getControlXDescription() {
        PluginDescription description = getDescription();

        return new ControlXPluginDescription(description.getName(), description.getVersion());
    }

    @Override
    public File getBaseFolder() {
        return super.getDataFolder();
    }

    @Override
    public Logger getPluginLogger() {
        return logger;
    }

    @Override
    public void loadMetrics() {
        new Metrics(this, 16329);
    }

    @Override
    public String colorize(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }

    @Override
    public String strip(String message) {
        return ChatColor.stripColor(message);
    }

    @Override
    public boolean isPlayerOnline(String playerName) {
        return proxy.getPlayer(playerName) != null;
    }

    @Override
    public void executeConsoleCommand(String command) {
        ProxyServer proxy = getProxy();

        proxy.getPluginManager().dispatchCommand(proxy.getConsole(), command);
    }

    @Override
    public Optional<String> getPlayerServerName(String playerName) {
        if (!isPlayerOnline(playerName)) return Optional.empty();

        ProxiedPlayer player = proxy.getPlayer(playerName);
        if (player == null) return Optional.empty();

        Optional<Server> currentServer = Optional.ofNullable(player.getServer());
        return currentServer.map(serverConnection -> serverConnection.getInfo().getName());
    }

    @Override
    public CompletableFuture<Boolean> isServerOnline(String serverName) {
        ServerInfo serverInfo = proxy.getServerInfo(serverName);
        if (serverInfo == null) return CompletableFuture.completedFuture(false);

        CompletableFuture<Boolean> future = new CompletableFuture<>();

        serverInfo.ping((result, error) -> future.complete(error == null));
        return future;
    }

    @Override
    public void sendPlayerToServer(String playerName, String sendServer) {
        ServerInfo serverInfo = proxy.getServerInfo(sendServer);
        if (serverInfo == null) return;

        ProxiedPlayer player = proxy.getPlayer(playerName);
        if (player == null) return;

        Server server = player.getServer();
        if (server != null && server.getInfo().getName().equals(sendServer)) return;

        player.connect(serverInfo);
    }

    @Override
    public void sendTitle(String playerName, String titleText, String subTitleText, int stay, int fadeIn, int fadeOut) {
        ProxiedPlayer player = proxy.getPlayer(playerName);
        if (player == null) return;

        Title title = proxy.createTitle();
        title.title(TextComponent.fromLegacyText(titleText));
        title.subTitle(TextComponent.fromLegacyText(subTitleText));
        title.stay(stay);
        title.fadeIn(fadeIn);
        title.fadeOut(fadeOut);

        player.sendTitle(title);
    }

    @Override
    public void sendPluginMessage(String channel, String message, String serverName) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(stream);

        try {
            out.writeUTF(message);
        } catch (IOException ignored) {
        }

        ServerInfo serverInfo = proxy.getServerInfo(serverName);
        if (serverInfo == null) return;

        serverInfo.sendData(channel, stream.toByteArray());
    }

    @Override
    public void sendConsoleMessage(String... messages) {
        for (String message : messages) {
            String colored = colorize(message);

            proxy.getConsole().sendMessage(TextComponent.fromLegacyText(colored));
        }
    }

}
