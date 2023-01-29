package me.davidetw.controlx.common.platform.proxy.config;

import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.BooleanConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.StringConfigValue;

public interface ProxyConfig {

    ConfigValue<String> LICENSE = new StringConfigValue("license", "your-license");

    ConfigValue<String> CONTROL_SERVER = new StringConfigValue("control.server", "DEFAULT");

    ConfigValue<Boolean> RETURN_HACKER = new BooleanConfigValue("return.hacker", true);
    ConfigValue<Boolean> RETURN_STAFFER = new BooleanConfigValue("return.staffer", true);

    ConfigValue<Boolean> SAVE_CONTROL_INFO = new BooleanConfigValue("save.control-info", true);

}
