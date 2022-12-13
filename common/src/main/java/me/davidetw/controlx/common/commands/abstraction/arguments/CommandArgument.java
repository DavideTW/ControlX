package me.davidetw.controlx.common.commands.abstraction.arguments;

public interface CommandArgument {

    // TODO: Aggiungere argument di default? tipo 1 per i controlli etc.

    boolean isRequired();

    boolean validate(String arg);

    String getErrorMessage(); // TODO: Vedere se mettere component
}
