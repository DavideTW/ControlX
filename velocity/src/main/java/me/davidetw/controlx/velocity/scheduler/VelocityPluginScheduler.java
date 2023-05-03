package me.davidetw.controlx.velocity.scheduler;

import me.davidetw.controlx.common.scheduler.PluginScheduler;
import me.davidetw.controlx.velocity.ControlXVelocityBootstrap;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public final class VelocityPluginScheduler implements PluginScheduler {

    private final ControlXVelocityBootstrap boostrap;
    private final Executor executor;

    public VelocityPluginScheduler(ControlXVelocityBootstrap boostrap) {
        this.boostrap = boostrap;

        this.executor = runnable -> boostrap.getProxy()
                .getScheduler()
                .buildTask(boostrap, runnable)
                .schedule();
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
                .buildTask(boostrap, runnable)
                .delay(time, unit)
                .schedule();
    }

    @Override
    public void repeatAsync(Runnable runnable, int time, TimeUnit unit) {
        boostrap.getProxy()
                .getScheduler()
                .buildTask(boostrap, runnable)
                .repeat(time, unit)
                .schedule();
    }

}
