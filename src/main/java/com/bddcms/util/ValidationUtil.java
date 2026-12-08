package com.bddcms.util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Set;

public final class ValidationUtil {

    private static final Set<String> BLOOD_GROUPS = Set.of("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");

    private ValidationUtil() {
    }

    public static String required(String value, String label) {
        return value == null || value.trim().isEmpty() ? label + " is required." : null;
    }

    public static String name(String value) {
        return value != null && value.matches("[A-Za-z .'-]{2,60}") ? null : "Please enter a valid name.";
    }

    public static String phone(String value) {
        return value != null && value.matches("[0-9]{10,15}") ? null : "Please enter a valid mobile number.";
    }

    public static String email(String value) {
        return value == null || value.isBlank() || value.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$") ? null : "Please enter a valid email.";
    }

    public static String date(String value) {
        try {
            LocalDate.parse(value);
            return null;
        } catch (DateTimeParseException | NullPointerException e) {
            return "Please enter a valid date (YYYY-MM-DD).";
        }
    }

    public static String bloodGroup(String value) {
        return BLOOD_GROUPS.contains(value) ? null : "Please select a blood group.";
    }

    public static String positive(String value, String label) {
        try {
            return Double.parseDouble(value) > 0 ? null : label + " must be greater than 0.";
        } catch (Exception e) {
            return label + " must be numeric.";
        }
    }

    public static String integer(String value, String label) {
        try {
            return Integer.parseInt(value) > 0 ? null : label + " must be positive.";
        } catch (Exception e) {
            return label + " must be a valid number.";
        }
    }
}
