package me.davidetw.controlx.common.config.abstraction.placeholder;

import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;

public interface ConfigPlaceholder {

    void replacePlaceholder(ControlXBootstrap bootstrap, String placeholder, String value);

}
