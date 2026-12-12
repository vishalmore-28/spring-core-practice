package com.NIT.LabTask9.validation;

/**
 * Shared validation helpers for LabTask9 singleton and prototype beans.
 */
public final class BeanValidator {

    private BeanValidator() {
    }

    public static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be null or blank");
        }
        return value.trim();
    }

    public static int requirePositiveInt(int value, String fieldName) {
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be greater than zero");
        }
        return value;
    }

    public static double requireNonNegativeDouble(Double value, String fieldName) {
        if (value == null || value < 0.0) {
            throw new IllegalArgumentException(fieldName + " must not be negative");
        }
        return value;
    }
}
