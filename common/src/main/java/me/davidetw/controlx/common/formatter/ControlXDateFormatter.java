package me.davidetw.controlx.common.formatter;

import java.text.SimpleDateFormat;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class ControlXDateFormatter {

    public ControlXDateFormatter() {}

    private static final SimpleDateFormat CONTROLS_FORMATTER = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

    private static final String INTERNAL_VERSION = "%%__NONCE__%%";
    private static final String TIMESTAMP = "%%__TIMESTAMP__%%";

    public static String formatDate(long millis) {
        return CONTROLS_FORMATTER.format(new Date(millis));
    }

    public static String getDiffDate(long millis) {
        Instant now = Instant.now();
        Instant instant = Instant.ofEpochMilli(millis);

        Period period = Period.between(
                instant.atZone(ZoneId.systemDefault()).toLocalDate(),
                now.atZone(ZoneId.systemDefault()).toLocalDate()
        );

        long diff = instant.until(now, ChronoUnit.MILLIS);

        int seconds = (int) (diff / 1000) % 60;
        int minutes = (int) (diff / (60 * 1000)) % 60;
        int hours = (int) (diff / (60 * 60 * 1000)) % 24;

        int days = period.getDays();

        int weeks = days / 7;
        days -= weeks * 7;

        int months = period.getMonths();
        int years = period.getYears();

        String diffString = String.format("%sY %sM %sw %sd %sh %sm %ss", years, months, weeks, days, hours, minutes, seconds);

        if (years == 0) diffString = diffString.replace("0Y ", "");
        if (months == 0) diffString = diffString.replace("0M ", "");
        if (weeks == 0) diffString = diffString.replace("0w ", "");
        if (days == 0) diffString = diffString.replace("0d ", "");
        if (hours == 0) diffString = diffString.replace("0h ", "");
        if (minutes == 0) diffString = diffString.replace("0m ", "");
        if (diff > 1000 && seconds == 0) diffString = diffString.replace("0s", "");

        return diffString;
    }

}