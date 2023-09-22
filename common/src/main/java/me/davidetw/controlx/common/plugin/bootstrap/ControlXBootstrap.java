package me.davidetw.controlx.common.plugin.bootstrap;

import me.davidetw.controlx.common.plugin.description.ControlXPluginDescription;

import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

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

    ControlXPluginDescription getControlXDescription(); // TODO: SPostare in proxy

    File getBaseFolder();

    Logger getLogger();

    default InputStream getResourceStream(String filePath) {
        return getClass().getClassLoader().getResourceAsStream(filePath);
    }

    default List<String> colorize(List<String> input) {
        return input.stream().map(this::colorize).collect(Collectors.toList());
    }

    String colorize(String message);

    String strip(String message);

    boolean isPlayerOnline(String playerName);

    void executeConsoleCommand(String command);

    void sendConsoleMessage(String... messages);

    default void sendException(String message, Exception exception) {
        getLogger().warning(message);
        exception.printStackTrace();
    }

}
