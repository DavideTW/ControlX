package me.davidetw.controlx.common.proxy.config;

import me.davidetw.controlx.common.config.abstraction.ConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.BooleanConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.IntegerConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.StringConfigValue;
import me.davidetw.controlx.common.config.abstraction.impl.StringListConfigValue;

import java.util.List;

public interface ProxyConfig {

    ConfigValue<String> LICENSE = new StringConfigValue("license", "your-license");

    ConfigValue<String> DATABASE_TYPE = new StringConfigValue("database.type", "MySQL");
    ConfigValue<String> MYSQL_HOST = new StringConfigValue("database.MySQL.host", "localhost");
    ConfigValue<String> MYSQL_DATABASE = new StringConfigValue("database.MySQL.database", "controlx");
    ConfigValue<String> MYSQL_USERNAME = new StringConfigValue("database.MySQL.username", "username");
    ConfigValue<String> MYSQL_PASSWORD = new StringConfigValue("database.MySQL.password", "password");
    ConfigValue<Integer> MYSQL_PORT = new IntegerConfigValue("database.MySQL.port", 3306);

    ConfigValue<String> CONTROL_SERVER = new StringConfigValue("control.server", "DEFAULT");
    ConfigValue<Boolean> CONTROL_COMMANDS_DISABLED = new BooleanConfigValue("control.command.deny", true);
    ConfigValue<List<String>> CONTROL_ALIASES = new StringListConfigValue("control.command.alias", List.of("ss"));
    ConfigValue<List<String>> CONTROL_WHITELISTED_COMMANDS = new StringListConfigValue("control.command.whitelist", List.of("/Invsee"));
    ConfigValue<List<String>> CONTROL_DISCONNECT_COMMANDS = new StringListConfigValue("control.command.disconnect", List.of("ban %hacker% Slog from hack control"));

    ConfigValue<Boolean> RETURN_HACKER = new BooleanConfigValue("return.hacker", true);
    ConfigValue<Boolean> RETURN_STAFFER = new BooleanConfigValue("return.staffer", true);

    ConfigValue<Boolean> TITLE_ENABLED = new BooleanConfigValue("title.enabled", true);
    ConfigValue<String> TITLE_TEXT = new StringConfigValue("title.title", "&4Hack control!");
    ConfigValue<String> SUBTITLE_TEXT = new StringConfigValue("title.subtitle", "&cDon't slog!");
    ConfigValue<Integer> STAY_SECONDS = new IntegerConfigValue("title.stay", 100);
    ConfigValue<Integer> FADEIN_SECONDS = new IntegerConfigValue("title.fadein", 10);
    ConfigValue<Integer> FADEOUT_SECONDS = new IntegerConfigValue("title.fadeout", 10);

    ConfigValue<Boolean> SAVE_CONTROL_INFO = new BooleanConfigValue("save.control-info", true);

}
