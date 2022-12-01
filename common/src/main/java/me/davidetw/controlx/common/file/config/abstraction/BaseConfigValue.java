package me.davidetw.controlx.common.file.config.abstraction;

import me.davidetw.controlx.common.file.config.adapter.ConfigAdapter;

import java.util.function.Function;

public abstract class BaseConfigValue<T> implements ConfigValue<T> {

    private String path;
    private final T defaultValue;
    private T currentValue;
    private Function<ConfigAdapter, T> loadFunction;

    public BaseConfigValue(T defaultValue) {
        this.defaultValue = defaultValue;
    }

    public BaseConfigValue(String path, T defaultValue, Function<ConfigAdapter, T> loadFunction) {
        this.path = path;
        this.defaultValue = defaultValue;
        this.loadFunction = loadFunction;
    }

    @Override
    public void loadValue(ConfigAdapter adapter) {
        currentValue = (path != null) ? loadFunction.apply(adapter) : defaultValue;
    }

    @Override
    public T getValue() {
        return currentValue;
    }
}
