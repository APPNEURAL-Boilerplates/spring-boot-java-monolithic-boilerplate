package com.example.monolith.modules.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.monolith.common.exception.ConflictException;
import com.example.monolith.common.exception.ResourceNotFoundException;
import com.example.monolith.modules.users.api.CreateUserRequest;
import com.example.monolith.modules.users.api.UpdateUserRequest;
import com.example.monolith.modules.users.domain.User;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class UsersServiceTest {

    private final UsersRepository repository = new InMemoryUsersRepository();
    private final UsersService service = new UsersService(repository);

    @Test
    void createUserStoresUser() {
        User user = service.createUser(new CreateUserRequest("Margaret Hamilton", "Margaret@Example.com"));

        assertThat(user.id()).isNotNull();
        assertThat(user.email()).isEqualTo("margaret@example.com");
        assertThat(service.getUser(user.id()).name()).isEqualTo("Margaret Hamilton");
    }

    @Test
    void createUserRejectsDuplicateEmail() {
        service.createUser(new CreateUserRequest("One", "duplicate@example.com"));

        assertThatThrownBy(() -> service.createUser(new CreateUserRequest("Two", "duplicate@example.com")))
            .isInstanceOf(ConflictException.class);
    }

    @Test
    void getUserRejectsMissingUser() {
        assertThatThrownBy(() -> service.getUser(UUID.randomUUID()))
            .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void updateUserUpdatesProvidedFieldsOnly() {
        User user = service.createUser(new CreateUserRequest("Original", "original@example.com"));

        User updated = service.updateUser(user.id(), new UpdateUserRequest("Changed", null));

        assertThat(updated.name()).isEqualTo("Changed");
        assertThat(updated.email()).isEqualTo("original@example.com");
    }
}
