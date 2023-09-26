package me.davidetw.controlx.common.proxy.plugin.bootstrap;

import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.plugin.description.ControlXPluginDescription;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public interface ProxyControlXBootstrap extends ControlXBootstrap {

    void loadMetrics();

    ControlXPluginDescription getControlXDescription();

    Optional<String> getPlayerServerName(String playerName);

    CompletableFuture<Boolean> isServerOnline(String serverName);

    void sendPlayerToServer(String playerName, String sendServer);

    void sendTitle(String playerName, String title, String subTitle, int stay, int fadeIn, int fadeOut);

    void sendPluginMessage(String channel, String message, String serverName);

}
