package me.davidetw.controlx.velocity;

import com.google.common.graph.ImmutableNetwork;
import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import me.davidetw.controlx.common.bootstrap.ControlXBoostrap;
import org.bstats.velocity.Metrics;

import java.io.File;
import java.nio.file.Path;
import java.util.logging.Logger;

@Plugin(id = "controlx",
        name = "ControlX-Velocity",
        version = "1.1.4", // TODO:
        description = "Simple plugin that allow your staff to control a suspicious player in total safety.",
        url = "https://docs.tw-project.it", // TODO:
        authors = {
                "DavideTW",
                "RobyFasa"
        }
)
public class ControlXVelocityBoostrap implements ControlXBoostrap {

    private final Logger logger;
    private final Path data;
    private final Metrics.Factory metricsFactory;

    @Inject
    public ControlXVelocityBoostrap(Logger logger, @DataDirectory Path data, Metrics.Factory metricsFactory) {
        this.logger = logger;
        this.data = data;
        this.metricsFactory = metricsFactory;
    }

    @Subscribe
    public void onEnable(ProxyInitializeEvent event){
        new ControlXVelocityPlugin(this);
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
    public void sendConsoleMessage(String... messages) { // TODO:

    }

    @Override
    public void sendException(String message, Exception exception) {

    }

    @Override
    public void sendError(String... messages) {

    }

    public Metrics.Factory getMetricsFactory() {
        return metricsFactory;
    }
}
