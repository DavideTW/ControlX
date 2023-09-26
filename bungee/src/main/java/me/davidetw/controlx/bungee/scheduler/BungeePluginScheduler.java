package me.davidetw.controlx.bungee.scheduler;

import me.davidetw.controlx.common.scheduler.PluginScheduler;
import me.davidetw.controlx.bungee.ControlXBungeeBootstrap;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public final class BungeePluginScheduler implements PluginScheduler {

    private final ControlXBungeeBootstrap boostrap;
    private final Executor executor;

    public BungeePluginScheduler(ControlXBungeeBootstrap boostrap) {
        this.boostrap = boostrap;

        this.executor = runnable -> boostrap.getProxy()
                .getScheduler()
                .runAsync(boostrap, runnable);
    }

    @Override
    public Executor sync() {
        return executor;
    }

    @Override
    public Executor async() {
        return executor;
    }

    @Override
    public void later(Runnable runnable, int time, TimeUnit unit) {
        laterAsync(runnable, time, unit);
    }

    @Override
    public void laterAsync(Runnable runnable, int time, TimeUnit unit) {
        boostrap.getProxy()
                .getScheduler()
                .schedule(boostrap, runnable, time, unit);
    }

    @Override
    public void repeatAsync(Runnable runnable, int time, TimeUnit unit) {
        boostrap.getProxy()
                .getScheduler()
                .schedule(boostrap, runnable, time, unit);
    }

}
