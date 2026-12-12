package com.NIT.Exam1.validation;

import java.util.Objects;

/**
 * Shared validation helpers for Exam1 Spring beans.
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

    public static double requireNonNegativeDouble(Double value, String fieldName) {
        if (value == null || value < 0.0) {
            throw new IllegalArgumentException(fieldName + " must not be negative");
        }
        return value;
    }

    public static <T> T requireNonNull(T dependency, String fieldName) {
        return Objects.requireNonNull(dependency, fieldName + " must not be null");
    }
}
