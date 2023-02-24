package me.davidetw.controlx.common.scheduler;

import java.util.concurrent.Executor;

public interface PluginScheduler {

    Executor sync();

    Executor async();

    default void execute(Runnable runnable) {
        sync().execute(runnable);
    }

    default void executeAsync(Runnable runnable) {
        async().execute(runnable);
    }

}
