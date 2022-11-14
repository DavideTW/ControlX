package me.davidetw.controlx.common.bootstrap;

import java.io.File;
import java.util.logging.Logger;

public interface ControlXBoostrap {

    File getBaseFolder();
    Logger getLogger();

    void sendConsoleMessage(String... messages);

    void sendException(String message, Exception exception);
}
