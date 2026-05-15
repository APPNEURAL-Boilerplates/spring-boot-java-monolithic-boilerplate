package com.example.monolith.modules.users;

import com.example.monolith.modules.users.domain.User;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryUsersRepository implements UsersRepository {

    private final Map<UUID, User> users = new ConcurrentHashMap<>();

    public InMemoryUsersRepository() {
        User sample = User.create("Ada Lovelace", "ada@example.com");
        users.put(sample.id(), sample);
    }

    @Override
    public List<User> findAll() {
        return users.values()
            .stream()
            .sorted(Comparator.comparing(User::createdAt))
            .toList();
    }

    @Override
    public Optional<User> findById(UUID id) {
        return Optional.ofNullable(users.get(id));
    }

    @Override
    public Optional<User> findByEmail(String email) {
        String normalizedEmail = User.normalizeEmail(email);
        return users.values()
            .stream()
            .filter(user -> user.email().equals(normalizedEmail))
            .findFirst();
    }

    @Override
    public User save(User user) {
        users.put(user.id(), user);
        return user;
    }

    @Override
    public boolean existsById(UUID id) {
        return users.containsKey(id);
    }

    @Override
    public void deleteById(UUID id) {
        users.remove(id);
    }
}
