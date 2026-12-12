package com.NIT.LabTask7.validation;

import java.util.Collection;
import java.util.Map;
import java.util.Objects;

/**
 * Shared validation helpers for LabTask7 domain entities and container beans.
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

    public static int requirePositiveInt(Integer value, String fieldName) {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be greater than zero");
        }
        return value;
    }

    public static int requireNonNegativeInt(Integer value, String fieldName) {
        if (value == null || value < 0) {
            throw new IllegalArgumentException(fieldName + " must not be negative");
        }
        return value;
    }

    public static double requireNonNegativeDouble(Double value, String fieldName) {
        if (value == null || value < 0.0) {
            throw new IllegalArgumentException(fieldName + " must not be negative");
        }
        return value;
    }

    public static <T extends Collection<?>> T requireNonEmptyCollection(T collection, String fieldName) {
        if (collection == null || collection.isEmpty() || collection.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException(fieldName + " must be non-empty and free of null elements");
        }
        return collection;
    }

    public static <K, V> Map<K, V> requireNonEmptyMap(Map<K, V> map, String fieldName) {
        if (map == null || map.isEmpty()
                || map.keySet().stream().anyMatch(Objects::isNull)
                || map.values().stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException(fieldName + " must be non-empty and free of null keys/values");
        }
        return map;
    }
}
