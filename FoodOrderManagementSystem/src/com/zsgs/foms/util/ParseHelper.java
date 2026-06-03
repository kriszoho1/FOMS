package com.zsgs.foms.util;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ParseHelper {

    private static final DecimalFormat MONEY_FORMAT = new DecimalFormat("0.00");

    private ParseHelper() {
    }

    public static Integer parsePositiveInt(String input) {
        Integer value = parseNonNegativeInt(input);
        if (value == null || value <= 0) return null;
        return value;
    }

    public static Integer parseNonNegativeInt(String input) {
        if (input == null) return null;
        String trimmed = input.trim();
        if (trimmed.isEmpty()) return null;
        long result = 0L;
        for (int i = 0; i < trimmed.length(); i++) {
            char c = trimmed.charAt(i);
            if (c < '0' || c > '9') return null;
            result = result * 10 + (c - '0');
            if (result > Integer.MAX_VALUE) return null;
        }
        return (int) result;
    }

    public static Double parsePositiveAmount(String input) {
        if (input == null || input.trim().isEmpty()) return null;
        try {
            double value = Double.parseDouble(input.trim());
            return value > 0 ? value : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static boolean isYes(String input) {
        if (input == null || input.trim().isEmpty()) return false;
        char first = input.trim().charAt(0);
        return first == 'Y' || first == 'y';
    }

    public static String formatMoney(double amount) {
        return "Rs." + MONEY_FORMAT.format(amount);
    }

    public static String formatDateTime(Long millis) {
        if (millis == null) return "-";
        return new SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.ROOT).format(new Date(millis));
    }
}
