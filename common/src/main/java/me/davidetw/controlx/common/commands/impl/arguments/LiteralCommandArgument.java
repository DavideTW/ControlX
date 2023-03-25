package me.davidetw.controlx.common.commands.impl.arguments;

import me.davidetw.controlx.common.commands.abstraction.arguments.AbstractCommandArgument;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.List;
import java.util.function.BiConsumer;

public final class LiteralCommandArgument extends AbstractCommandArgument {

    private final List<String> options;

    public LiteralCommandArgument(boolean required, List<String> options, BiConsumer<ControlXSender, String> onFailure) {
        super(required, onFailure);

        this.options = options;
    }

    @Override
    public boolean validate(String arg) {
        return options.contains(arg);
    }

}
