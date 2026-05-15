package com.example.monolith.app;

import com.example.monolith.common.api.ApiResponse;
import com.example.monolith.common.web.RequestIds;
import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RootController {

    private final String applicationName;

    public RootController(@Value("${spring.application.name}") String applicationName) {
        this.applicationName = applicationName;
    }

    @GetMapping("/")
    public ApiResponse<Map<String, Object>> index(HttpServletRequest request) {
        Map<String, Object> data = Map.of(
            "name", applicationName,
            "status", "running",
            "timestamp", Instant.now().toString(),
            "endpoints", List.of(
                "GET /health",
                "GET /api/v1/users",
                "POST /api/v1/users",
                "GET /actuator/health"
            )
        );

        return ApiResponse.success(data, RequestIds.from(request));
    }
}
