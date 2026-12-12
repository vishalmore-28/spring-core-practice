package com.NIT.LabTask13.validation;

import java.util.Objects;

/**
 * Validation guards for component-scanned services and consumer beans.
 */
public final class BeanValidator {

    private BeanValidator() {
    }

    public static <T> T requireNonNull(T dependency, String fieldName) {
        return Objects.requireNonNull(dependency, fieldName + " must not be null");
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
}
