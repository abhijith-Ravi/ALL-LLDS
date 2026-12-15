package utils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public final class ValidateData {

    private ValidateData() {}

    public static String nonEmpty(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    field + " cannot be empty"
            );
        }
        return value.trim();
    }

    public static int positiveInt(String value, String field) {
        int num;

        try {
            num = Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    field + " must be an integer"
            );
        }

        if (num <= 0) {
            throw new IllegalArgumentException(
                    field + " must be positive"
            );
        }

        return num;
    }

    public static BigDecimal positiveDecimal(
            String value, String field) {

        BigDecimal num;

        try {
            num = new BigDecimal(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    field + " must be a valid number"
            );
        }

        if (num.signum() <= 0) {
            throw new IllegalArgumentException(
                    field + " must be positive"
            );
        }

        return num;
    }

    public static LocalDate validDate(String value, String field) {
        try {
            return LocalDate.parse(value.trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    field + " has an invalid date"
            );
        }
    }
}