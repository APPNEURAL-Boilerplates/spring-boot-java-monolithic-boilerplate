package com.example.monolith.common.api;

import java.util.Map;

public record ApiError(
        String code,
        String message,
        Map<String, String> details
) {
    public static ApiError of(String code, String message) {
        return new ApiError(code, message, Map.of());
    }

    public static ApiError of(String code, String message, Map<String, String> details) {
        return new ApiError(code, message, details == null ? Map.of() : details);
    }

    public static ApiError withDetails(String code, String message, java.util.List<com.example.monolith.common.api.FieldViolation> violations) {
        Map<String, String> details = violations == null
                ? Map.of()
                : violations.stream().collect(java.util.stream.Collectors.toMap(
                        com.example.monolith.common.api.FieldViolation::field,
                        com.example.monolith.common.api.FieldViolation::message,
                        (a, b) -> a));
        return new ApiError(code, message, details);
    }
}
