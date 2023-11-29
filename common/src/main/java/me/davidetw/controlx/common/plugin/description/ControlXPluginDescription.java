package me.davidetw.controlx.common.plugin.description;

public final class ControlXPluginDescription {

    private final String name;
    private final String version;

    private static final String INTERNAL_VERSION = "%%__NONCE__%%";
    private static final String TIMESTAMP = "%%__TIMESTAMP__%%";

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
        return name.equals(that.name) && version.equals(that.version);
    }

}
