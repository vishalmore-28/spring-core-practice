package com.NIT.Exam2.validation;

import java.util.Collection;
import java.util.Objects;

/**
 * Shared validation helpers for Exam2 beans.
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

    public static <T> T requireNonNull(T value, String fieldName) {
        return Objects.requireNonNull(value, fieldName + " must not be null");
    }

    public static <T extends Collection<?>> T requireNonEmptyCollection(T collection, String fieldName) {
        if (collection == null || collection.isEmpty() || collection.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException(fieldName + " must be non-empty and free of null elements");
        }
        return collection;
    }
}
