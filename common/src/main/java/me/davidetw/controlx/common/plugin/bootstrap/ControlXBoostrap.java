package me.davidetw.controlx.common.plugin.bootstrap;

import me.davidetw.controlx.common.plugin.description.ControlXPluginDescription;
import net.kyori.adventure.text.Component;

import java.io.File;
import java.io.InputStream;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Logger;

public interface ControlXBoostrap {

    ControlXPluginDescription INTERNAL_DESCRIPTION = new ControlXPluginDescription("ControlX", "1.2.0");

    default ControlXPluginDescription getInternalDescription() {
        return INTERNAL_DESCRIPTION;
    }

    default String[] getAuthors() {
        return new String[]{
                "DavideTW",
                "RobyFasa"
        };
    }

    ControlXPluginDescription getDescription();

    File getBaseFolder();

    Logger getLogger();

    void loadMetrics();

    default InputStream getResourceStream(String fileName) {
        return getClass().getClassLoader().getResourceAsStream(fileName + ".yml");
    }

    Component colorize(String message);

    boolean isPlayerOnline(String playerName);

    String getPlayerServerName(String playerName);

    CompletableFuture<Boolean> isServerOnline(String serverName);

    void sendPlayerToServer(String playerName, String playerServer);

    void sendTitle(String playerName, String title, String subTitle, int stay, int fadeIn, int fadeOut);

    void sendConsoleMessage(String... messages);

    void sendException(String message, Exception exception);

}
