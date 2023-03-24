package me.davidetw.controlx.common.commands.abstraction.arguments;

import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.function.BiConsumer;

public abstract class AbstractCommandArgument implements CommandArgument {

    private final boolean required;
    private final BiConsumer<ControlXSender, String> onFailure;

    public AbstractCommandArgument(boolean required, BiConsumer<ControlXSender, String> onFailure) {
        this.required = required;
        this.onFailure = onFailure;
    }

    @Override
    public final boolean isRequired() {
        return required;
    }

    @Override
    public final BiConsumer<ControlXSender, String> onFailure() {
        return onFailure;
    }

}
