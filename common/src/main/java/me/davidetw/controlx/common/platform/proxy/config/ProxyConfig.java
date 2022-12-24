package me.davidetw.controlx.common.platform.proxy.config;

import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.BooleanConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.StringConfigValue;

public final class ProxyConfig {

    private ProxyConfig() { }


    public static ConfigValue<String> LICENSE = new StringConfigValue("license", "your-license");

    public static ConfigValue<Boolean> RETURN_HACKER = new BooleanConfigValue("return.hacker", true);
    public static ConfigValue<Boolean> RETURN_STAFFER = new BooleanConfigValue("return.staffer", true);

}
