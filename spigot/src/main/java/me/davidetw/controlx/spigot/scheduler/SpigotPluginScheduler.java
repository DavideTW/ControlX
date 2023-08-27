package me.davidetw.controlx.spigot.scheduler;

import me.davidetw.controlx.common.scheduler.PluginScheduler;
import me.davidetw.controlx.spigot.ControlXSpigotBootstrap;
import me.davidetw.controlx.spigot.ControlXSpigotPlugin;
import org.bukkit.Bukkit;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public final class SpigotPluginScheduler implements PluginScheduler {

    private final ControlXSpigotBootstrap bootstrap;
    private final Executor syncExecutor;
    private final Executor asyncExecutor;

    public SpigotPluginScheduler(ControlXSpigotPlugin plugin) {
        this.bootstrap = plugin.getBoostrap();

        this.syncExecutor = runnable -> Bukkit.getScheduler().runTask(bootstrap, runnable);
        this.asyncExecutor = runnable -> Bukkit.getScheduler().runTaskAsynchronously(bootstrap, runnable);
    }

    @Override
    public Executor sync() {
        return syncExecutor;
    }

    @Override
    public Executor async() {
        return asyncExecutor;
    }

    @Override
    public void later(Runnable runnable, int time, TimeUnit unit) {
        Bukkit.getScheduler().runTaskLater(bootstrap, runnable, convertToTicks(time, unit));
    }

    @Override
    public void laterAsync(Runnable runnable, int time, TimeUnit unit) {
        Bukkit.getScheduler().runTaskLaterAsynchronously(bootstrap, runnable, convertToTicks(time, unit));
    }

    @Override
    public void repeatAsync(Runnable runnable, int time, TimeUnit unit) {
        Bukkit.getScheduler().runTaskTimerAsynchronously(bootstrap, runnable, 0, convertToTicks(time, unit));
    }

    private long convertToTicks(int time, TimeUnit unit) {
        return unit.toSeconds(time) / 20;
    }

}
