package me.davidetw.controlx.common.file.config;

public enum Language { // TODO: Differenziare parte bukkit da proxy

    PREFIX("", new ConfigValue.StringConfigValue("Controlx")),
    BOOLEAN("", new ConfigValue<>(true));

    private String path;
    private final ConfigValue<?> value;

    Language(String path, ConfigValue<?> value) {
        this.path = path;
        this.value = value;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public ConfigValue<?> getValue() {
        return value;
    }
}
