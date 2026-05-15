package com.example.monolith.modules.users;

import com.example.monolith.common.exception.BadRequestException;
import com.example.monolith.common.exception.ConflictException;
import com.example.monolith.common.exception.ResourceNotFoundException;
import com.example.monolith.modules.users.api.CreateUserRequest;
import com.example.monolith.modules.users.api.UpdateUserRequest;
import com.example.monolith.modules.users.domain.User;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class UsersService {

    private final UsersRepository usersRepository;

    public UsersService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public List<User> listUsers() {
        return usersRepository.findAll();
    }

    public User getUser(UUID id) {
        return usersRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public User createUser(CreateUserRequest request) {
        String normalizedEmail = User.normalizeEmail(request.email());
        ensureEmailAvailable(normalizedEmail, null);

        User user = User.create(request.name().trim(), normalizedEmail);
        return usersRepository.save(user);
    }

    public User updateUser(UUID id, UpdateUserRequest request) {
        if (request.isEmpty()) {
            throw new BadRequestException("At least one field must be provided");
        }

        User existing = getUser(id);

        String nextName = request.name() == null ? null : request.name().trim();
        if (nextName != null && nextName.isBlank()) {
            throw new BadRequestException("name cannot be blank");
        }

        String nextEmail = request.email() == null ? null : User.normalizeEmail(request.email());
        if (nextEmail != null && nextEmail.isBlank()) {
            throw new BadRequestException("email cannot be blank");
        }

        if (nextEmail != null) {
            ensureEmailAvailable(nextEmail, id);
        }

        User updated = existing.update(nextName, nextEmail);
        return usersRepository.save(updated);
    }

    public void deleteUser(UUID id) {
        if (!usersRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        usersRepository.deleteById(id);
    }

    private void ensureEmailAvailable(String email, UUID currentUserId) {
        usersRepository.findByEmail(email)
            .filter(user -> !Objects.equals(user.id(), currentUserId))
            .ifPresent(user -> {
                throw new ConflictException("Email is already in use");
            });
    }
}
