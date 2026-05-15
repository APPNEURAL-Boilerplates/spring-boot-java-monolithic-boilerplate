package com.example.monolith.modules.users.api;

import com.example.monolith.modules.users.domain.User;
import java.time.Instant;
import java.util.UUID;

public record UserResponse(
    UUID id,
    String name,
    String email,
    Instant createdAt,
    Instant updatedAt
) {
    public static UserResponse from(User user) {
        return new UserResponse(
            user.id(),
            user.name(),
            user.email(),
            user.createdAt(),
            user.updatedAt()
        );
    }
}
