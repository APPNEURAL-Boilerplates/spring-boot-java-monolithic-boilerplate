package com.example.monolith.common.api;

import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import org.springframework.http.ResponseEntity;

public class ResponseFactory {

    public static <T> ResponseEntity<ApiResponse<T>> ok(T data, HttpServletRequest request) {
        ApiResponse<T> response = new ApiResponse<>(true, data, null, getRequestId(request), Instant.now());
        return ResponseEntity.ok(response);
    }

    private static String getRequestId(HttpServletRequest request) {
        String requestId = request.getHeader("X-Request-Id");
        return requestId != null ? requestId : java.util.UUID.randomUUID().toString();
    }
}
