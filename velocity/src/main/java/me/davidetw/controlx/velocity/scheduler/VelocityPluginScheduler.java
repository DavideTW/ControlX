package me.davidetw.controlx.velocity.scheduler;

import me.davidetw.controlx.common.scheduler.PluginScheduler;
import me.davidetw.controlx.velocity.ControlXVelocityBoostrap;

import java.util.concurrent.Executor;

public class VelocityPluginScheduler implements PluginScheduler {

    private final Executor executor;

    public VelocityPluginScheduler(ControlXVelocityBoostrap boostrap) {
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

}
