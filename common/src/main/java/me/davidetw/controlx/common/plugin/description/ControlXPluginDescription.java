package me.davidetw.controlx.common.plugin.description;

import java.util.Objects;

public final class ControlXPluginDescription {

    private final String name;
    private final String version;

    public ControlXPluginDescription(String name, String version) {
        this.name = name;
        this.version = version;
    }

    public String getName() {
        return name;
    }

    public String getVersion() {
        return version;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ControlXPluginDescription that = (ControlXPluginDescription) o;
        return Objects.equals(name, that.name) && Objects.equals(version, that.version);
    }

}
