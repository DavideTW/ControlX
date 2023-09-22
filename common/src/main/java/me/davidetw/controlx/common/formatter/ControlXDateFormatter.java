package me.davidetw.controlx.common.formatter;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class ControlXDateFormatter {

    public ControlXDateFormatter() {}

    private static final DateTimeFormatter DB_FORMATTER = DateTimeFormatter
            .ofPattern("yyyy-MM-dd HH:m:ss")
            .withZone(ZoneId.systemDefault());
    private static final DateTimeFormatter CONTROLS_FORMATTER = DateTimeFormatter
            .ofPattern("dd-MM-yyyy HH:mm:ss")
            .withZone(ZoneId.systemDefault());

    public static String convertToDBDate(String date) {
        return DB_FORMATTER.format(CONTROLS_FORMATTER.parse(date));
    }

    public static String convertToControlsDate(String date) {
        return CONTROLS_FORMATTER.format(DB_FORMATTER.parse(date));
    }

    public static String getNowDate() {
        return CONTROLS_FORMATTER.format(LocalDateTime.now());
    }

    public static String getDiffDate(String date) {
        Instant now = Instant.now();

        Instant instant = Instant.from(CONTROLS_FORMATTER.parse(date));

        Period period = Period.between(
                LocalDate.ofInstant(instant, ZoneId.systemDefault()),
                LocalDate.ofInstant(now, ZoneId.systemDefault())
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
        if (seconds == 0) diffString = diffString.replace("0s", "");

        return diffString;
    }

}
