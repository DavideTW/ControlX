package me.davidetw.controlx.common.commands.impl.arguments;

import me.davidetw.controlx.common.commands.abstraction.arguments.AbstractCommandArgument;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.function.BiConsumer;

public final class PositiveIntegerCommandArgument extends AbstractCommandArgument {

    public PositiveIntegerCommandArgument(boolean required, BiConsumer<ControlXSender, String> onFailure) {
        super(required, onFailure);
    }

    @Override
    public boolean validate(String arg) {
        try {
            return Integer.parseInt(arg) >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}
