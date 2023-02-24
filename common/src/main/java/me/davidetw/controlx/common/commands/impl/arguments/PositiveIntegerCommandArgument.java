package me.davidetw.controlx.common.commands.impl.arguments;

import me.davidetw.controlx.common.commands.abstraction.arguments.AbstractCommandArgument;

public final class PositiveIntegerCommandArgument extends AbstractCommandArgument {

    public PositiveIntegerCommandArgument(boolean required, String errorMessage) {
        super(required, errorMessage);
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
