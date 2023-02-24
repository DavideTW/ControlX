package me.davidetw.controlx.common.commands.abstraction.arguments;

public abstract class AbstractCommandArgument implements CommandArgument {

    private final boolean required;
    private final String errorMessage;

    public AbstractCommandArgument(boolean required, String errorMessage) {
        this.required = required;
        this.errorMessage = errorMessage;
    }

    @Override
    public final boolean isRequired() {
        return required;
    }

    @Override
    public final String getErrorMessage() {
        return errorMessage;
    }

}
