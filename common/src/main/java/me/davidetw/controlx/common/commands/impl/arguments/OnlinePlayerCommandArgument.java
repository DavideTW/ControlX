package me.davidetw.controlx.common.commands.impl.arguments;

import me.davidetw.controlx.common.commands.abstraction.arguments.AbstractCommandArgument;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBootstrap;

public final class OnlinePlayerCommandArgument extends AbstractCommandArgument {

    private final ControlXBootstrap boostrap;

    public OnlinePlayerCommandArgument(ControlXBootstrap boostrap, boolean required, String errorMessage) {
        super(required, errorMessage);
        this.boostrap = boostrap;
    }

    @Override
    public boolean validate(String arg) {
        return boostrap.isPlayerOnline(arg);
    }

}
