package me.davidetw.controlx.common.utils;

public class Utils {

    public static boolean isInteger(String input) {
        try {
            Integer.parseInt(input);

            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

}
