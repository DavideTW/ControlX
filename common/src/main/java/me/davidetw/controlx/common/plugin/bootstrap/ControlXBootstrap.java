package me.davidetw.controlx.common.plugin.bootstrap;

import me.davidetw.controlx.common.plugin.description.ControlXPluginDescription;

import java.io.File;
import java.io.InputStream;
import java.util.logging.Logger;

public interface ControlXBootstrap {

    ControlXPluginDescription INTERNAL_DESCRIPTION = new ControlXPluginDescription("ControlX", "@version@");

    default ControlXPluginDescription getInternalDescription() {
        return INTERNAL_DESCRIPTION;
    }

    default String[] getAuthors() {
        return new String[]{
                "DavideTW",
                "RobyFasa"
        };
    }

    ControlXPluginDescription getControlXDescription();

    File getBaseFolder();

    Logger getLogger();

    default InputStream getResourceStream(String filePath) {
        return getClass().getClassLoader().getResourceAsStream(filePath);
    }

    String colorize(String message);

    String strip(String message);

    boolean isPlayerOnline(String playerName);

    void sendConsoleMessage(String... messages);

    default void sendException(String message, Exception exception) { // TODO: Testing
        sendConsoleMessage(message);
        exception.printStackTrace();
    }

}
