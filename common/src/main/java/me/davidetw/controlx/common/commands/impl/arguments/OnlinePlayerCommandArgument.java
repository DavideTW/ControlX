package me.davidetw.controlx.common.commands.impl.arguments;

import me.davidetw.controlx.common.commands.abstraction.arguments.AbstractCommandArgument;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;

public final class OnlinePlayerCommandArgument extends AbstractCommandArgument {

    private final ControlXBoostrap boostrap;

    public OnlinePlayerCommandArgument(ControlXBoostrap boostrap, boolean required, String errorMessage) {
        super(required, errorMessage);
        this.boostrap = boostrap;
    }

    @Override
    public boolean validate(String arg) {
        return boostrap.isPlayerOnline(arg);
    }

}
