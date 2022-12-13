package me.davidetw.controlx.common.commands.abstraction.arguments;

public abstract class AbstractCommandArgument implements CommandArgument {

    private final boolean required;
    private final String errorMessage;

    public AbstractCommandArgument(boolean required, String erorrMessage){
        this.required = required;
        this.errorMessage = erorrMessage;
    }

    @Override
    public boolean isRequired() {
        return required;
    }

    @Override
    public String getErrorMessage() {
        return errorMessage;
    }
}
