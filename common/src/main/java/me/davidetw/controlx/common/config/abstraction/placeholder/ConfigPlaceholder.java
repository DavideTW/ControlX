package me.davidetw.controlx.common.config.abstraction.placeholder;

public interface ConfigPlaceholder<T> {

    void replaceInternalPlaceholder(String placeholder, String value);

    T replacePlaceholder(String placeholder, String value); // TODO: Vedere se cambiare in T extends something
}
