package me.davidetw.controlx.common.config.abstraction.impl;

import me.davidetw.controlx.common.config.abstraction.BaseConfigValue;
import me.davidetw.controlx.common.config.abstraction.model.FastCommand;
import me.davidetw.controlx.common.config.abstraction.placeholder.ConfigColourable;
import me.davidetw.controlx.common.config.abstraction.placeholder.ConfigPlaceholder;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;

import java.util.ArrayList;
import java.util.List;

public final class FastCommandListConfigValue extends BaseConfigValue<List<FastCommand>> implements ConfigColourable {

    public FastCommandListConfigValue(List<FastCommand> defaultValue) {
        super(defaultValue);
    }

    public FastCommandListConfigValue(String path, List<FastCommand> defaultValue) {
        super(path, defaultValue, configAdapter -> configAdapter.getFastCommandsList(path, defaultValue));
    }

    @Override
    public void applyColor(ControlXBootstrap bootstrap) {
        List<FastCommand> newCommands = new ArrayList<>();

        currentValue.forEach(command -> {
            String text = bootstrap.colorize(command.getText());
            String hoverMessage = bootstrap.colorize(command.getHoverMessage());

            newCommands.add(new FastCommand(text, hoverMessage, command.getClickAction(), command.getClickMessage()));
        });

        currentValue = newCommands;
    }

}

