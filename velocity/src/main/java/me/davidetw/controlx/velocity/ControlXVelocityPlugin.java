package me.davidetw.controlx.velocity;

import com.google.inject.Inject;
import me.davidetw.controlx.common.config.FileManager;
import me.davidetw.controlx.common.config.adapter.ConfigAdapter;
import me.davidetw.controlx.common.platform.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.scheduler.PluginScheduler;
import org.bstats.velocity.Metrics;

import java.io.File;

public class ControlXVelocityPlugin extends ProxyControlXPlugin {

    private final Metrics.Factory metricsFactory;

    @Inject
    public ControlXVelocityPlugin(ControlXVelocityBoostrap boostrap) {
        super(boostrap);
        this.metricsFactory = boostrap.getMetricsFactory();
    }

    @Override
    public PluginScheduler getScheduler() {
        return null;
    }

    @Override
    public void loadMetrics() {
        int pluginId = 1234; // TODO:
        metricsFactory.make(this, pluginId);
    }

    @Override
    public ConfigAdapter provideConfigAdapter(File configFile) {
        return null;
    }

    @Override
    public void registerCommands() {

    }

    @Override
    public void registerListeners() {

    }

    @Override
    public FileManager getFileManager() {
        return null;
    }

    @Override
    public File getPluginFolder() {
        return getBoostrap().getBaseFolder();
    }
}
