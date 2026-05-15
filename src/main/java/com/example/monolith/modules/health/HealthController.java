package com.example.monolith.modules.health;

import com.example.monolith.common.api.ApiResponse;
import com.example.monolith.common.api.ResponseFactory;
import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping
    public ResponseEntity<ApiResponse<HealthResponse>> health(HttpServletRequest request) {
        return ResponseFactory.ok(new HealthResponse("healthy", Instant.now()), request);
    }

    public record HealthResponse(String status, Instant timestamp) {
    }
}
