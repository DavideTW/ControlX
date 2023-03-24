package me.davidetw.controlx.common.commands.abstraction.arguments;

import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.function.BiConsumer;

public interface CommandArgument {

    boolean isRequired();

    boolean validate(String arg);

    BiConsumer<ControlXSender, String> onFailure();

}
