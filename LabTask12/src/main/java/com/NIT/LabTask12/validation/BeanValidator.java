package com.NIT.LabTask12.validation;

import java.util.Objects;

/**
 * Shared validation helpers for LabTask12 autowired strategy collaborators.
 */
public final class BeanValidator {

    private BeanValidator() {
    }

    public static <T> T requireNonNull(T dependency, String fieldName) {
        return Objects.requireNonNull(dependency, fieldName + " must not be null");
    }
}
