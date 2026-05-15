package com.example.monolith.modules.users.domain;

import java.time.Instant;
import java.util.UUID;

public record User(
    UUID id,
    String name,
    String email,
    Instant createdAt,
    Instant updatedAt
) {
    public static User create(String name, String email) {
        Instant now = Instant.now();
        return new User(UUID.randomUUID(), name, normalizeEmail(email), now, now);
    }

    public User update(String name, String email) {
        return new User(
            id,
            name == null ? this.name : name,
            email == null ? this.email : normalizeEmail(email),
            createdAt,
            Instant.now()
        );
    }

    public static String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }
}
