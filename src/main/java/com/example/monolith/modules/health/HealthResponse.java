package com.example.monolith.modules.health;

import java.time.Instant;
import java.util.Map;

public record HealthResponse(
    String status,
    Instant timestamp,
    Map<String, String> checks
) {
}
