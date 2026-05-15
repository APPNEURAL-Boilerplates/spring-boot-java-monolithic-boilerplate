package com.example.monolith.modules.users;

import com.example.monolith.modules.users.domain.User;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UsersRepository {

    List<User> findAll();

    Optional<User> findById(UUID id);

    Optional<User> findByEmail(String email);

    User save(User user);

    boolean existsById(UUID id);

    void deleteById(UUID id);
}
