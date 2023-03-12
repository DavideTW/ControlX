package me.davidetw.controlx.common.scheduler;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public interface PluginScheduler {

    Executor sync();

    Executor async();

    default void execute(Runnable runnable) {
        sync().execute(runnable);
    }

    default void executeAsync(Runnable runnable) {
        async().execute(runnable);
    }

    void later(Runnable runnable, int time, TimeUnit unit);

    void laterAsync(Runnable runnable, int time, TimeUnit unit);

    void repeatAsync(Runnable runnable, int time, TimeUnit unit);

}
