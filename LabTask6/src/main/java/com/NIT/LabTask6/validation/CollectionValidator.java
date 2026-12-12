package com.NIT.LabTask6.validation;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

/**
 * Validation helpers for Spring-injected collection and map properties.
 */
public final class CollectionValidator {

    private CollectionValidator() {
    }

    public static List<String> requireNonEmptyList(List<String> values, String fieldName) {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be null or empty");
        }
        List<String> cleaned = new ArrayList<>(values.size());
        for (String item : values) {
            cleaned.add(requireNonBlank(item, fieldName + " element"));
        }
        return cleaned;
    }

    public static Vector<String> requireNonEmptyVector(Vector<String> values, String fieldName) {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be null or empty");
        }
        Vector<String> cleaned = new Vector<>(values.size());
        for (String item : values) {
            cleaned.add(requireNonBlank(item, fieldName + " element"));
        }
        return cleaned;
    }

    public static Set<String> requireNonEmptySet(Set<String> values, String fieldName) {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be null or empty");
        }
        Set<String> cleaned = new LinkedHashSet<>(values.size());
        for (String item : values) {
            cleaned.add(requireNonBlank(item, fieldName + " element"));
        }
        return cleaned;
    }

    public static Map<String, String> requireNonEmptyMap(Map<String, String> values, String fieldName) {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be null or empty");
        }
        Map<String, String> cleaned = new LinkedHashMap<>(values.size());
        for (Map.Entry<String, String> entry : values.entrySet()) {
            String key = requireNonBlank(entry.getKey(), fieldName + " key");
            String val = requireNonBlank(entry.getValue(), fieldName + " value");
            cleaned.put(key, val);
        }
        return cleaned;
    }

    private static String requireNonBlank(String value, String label) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " must not be null or blank");
        }
        return value.trim();
    }
}
