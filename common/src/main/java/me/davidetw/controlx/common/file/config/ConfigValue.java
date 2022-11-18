package me.davidetw.controlx.common.file.config;

public class ConfigValue<T> {

    protected T value;

    public ConfigValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public static class StringConfigValue extends ConfigValue<String>{

        public StringConfigValue(String value) {
            super(value);
        }
    }
}
