package com.bankaccounts.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DateUtils {

    public static boolean isRetroactive(String date) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime formattedDate = formatToDateTime(date);

        return formattedDate.isBefore(now);
    }

    public static String formatToString(LocalDateTime dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return dateTime.format(formatter);
    }

    public static LocalDateTime formatToDateTime(String date) {
        if (date == null || date.trim().isEmpty()) {
            return LocalDateTime.now();
        } else {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate formattedDate = LocalDate.parse(date, formatter);

            return formattedDate.atTime(LocalTime.now());
        }
    }

    public static LocalDate getDate(LocalDateTime timestamp) {
        LocalDate date = timestamp.toLocalDate();
        return date;
    }
}
