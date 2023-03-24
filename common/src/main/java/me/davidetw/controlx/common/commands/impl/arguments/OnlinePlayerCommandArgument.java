package me.davidetw.controlx.common.commands.impl.arguments;

import me.davidetw.controlx.common.commands.abstraction.arguments.AbstractCommandArgument;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;
import me.davidetw.controlx.common.sender.ControlXSender;

import java.util.function.BiConsumer;

public final class OnlinePlayerCommandArgument extends AbstractCommandArgument {

    private final ControlXBootstrap boostrap;

    public OnlinePlayerCommandArgument(ControlXBootstrap boostrap, boolean required, BiConsumer<ControlXSender, String> onFailure) {
        super(required, onFailure);
        this.boostrap = boostrap;
    }

    @Override
    public boolean validate(String arg) {
        return boostrap.isPlayerOnline(arg);
    }

}
