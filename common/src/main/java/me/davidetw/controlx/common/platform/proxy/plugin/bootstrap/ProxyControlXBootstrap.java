package me.davidetw.controlx.common.platform.proxy.plugin.bootstrap;

import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;

import java.util.concurrent.CompletableFuture;

public interface ProxyControlXBootstrap extends ControlXBootstrap {

    void loadMetrics();

    String getPlayerServerName(String playerName);

    CompletableFuture<Boolean> isServerOnline(String serverName);

    void sendPlayerToServer(String playerName, String playerServer);

    void sendTitle(String playerName, String title, String subTitle, int stay, int fadeIn, int fadeOut);

    void sendPluginMessage(String channel, String message, String serverName);

}
