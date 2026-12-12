package com.NIT.Exam3.validation;

import java.util.Objects;

/**
 * Shared validation guards for Exam3 order and payment services.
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

    public static double requirePositiveAmount(double amount) {
        if (amount <= 0.0) {
            throw new IllegalArgumentException("Order amount must be greater than zero");
        }
        return amount;
    }

    public static <T> T requireNonNull(T dependency, String fieldName) {
        return Objects.requireNonNull(dependency, fieldName + " must not be null");
    }
}
