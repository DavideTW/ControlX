package me.davidetw.controlx.common.commands.arguments.impl;

import me.davidetw.controlx.common.commands.arguments.AbstractCommandArgument;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.Collection;
import java.util.function.BiConsumer;

public final class LiteralCommandArgument extends AbstractCommandArgument {

    private final Collection<String> options;

    public LiteralCommandArgument(boolean required, Collection<String> options, BiConsumer<ControlXSender, String> onFailure) {
        super(required, onFailure);

        this.options = options;
    }

    @Override
    public boolean validate(String arg) {
        return options.contains(arg);
    }

}
