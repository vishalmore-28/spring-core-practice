package com.NIT.ClassTask.validation;

/**
 * Shared validation guards for payment providers and property-configured beans.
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

    public static String requireDigits(String value, int minLength, String fieldName) {
        String trimmed = requireNonBlank(value, fieldName);
        if (!trimmed.matches("\\d{" + minLength + ",}")) {
            throw new IllegalArgumentException(fieldName + " must contain at least " + minLength + " digits");
        }
        return trimmed;
    }

    public static double requirePositiveAmount(double amount) {
        if (amount <= 0.0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
        return amount;
    }
}
