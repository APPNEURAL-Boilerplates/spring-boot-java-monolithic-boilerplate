package com.example.monolith.modules.users.api;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UpdateUserRequest(
    @Size(max = 100, message = "name must be at most 100 characters")
    String name,

    @Email(message = "email must be valid")
    @Size(max = 255, message = "email must be at most 255 characters")
    String email
) {
    public boolean isEmpty() {
        return name == null && email == null;
    }
}
