package com.example.monolith.modules.users;

import com.example.monolith.common.api.ApiResponse;
import com.example.monolith.common.web.RequestIds;
import com.example.monolith.modules.users.api.CreateUserRequest;
import com.example.monolith.modules.users.api.UpdateUserRequest;
import com.example.monolith.modules.users.api.UserResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UsersController {

    private final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @GetMapping
    public ApiResponse<List<UserResponse>> listUsers(HttpServletRequest request) {
        List<UserResponse> users = usersService.listUsers()
            .stream()
            .map(UserResponse::from)
            .toList();

        return ApiResponse.success(users, RequestIds.from(request));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(
        @Valid @RequestBody CreateUserRequest body,
        HttpServletRequest request
    ) {
        UserResponse user = UserResponse.from(usersService.createUser(body));
        return ResponseEntity
            .created(URI.create("/api/v1/users/" + user.id()))
            .body(ApiResponse.success(user, RequestIds.from(request)));
    }

    @GetMapping("/{id}")
    public ApiResponse<UserResponse> getUser(@PathVariable UUID id, HttpServletRequest request) {
        return ApiResponse.success(UserResponse.from(usersService.getUser(id)), RequestIds.from(request));
    }

    @PatchMapping("/{id}")
    public ApiResponse<UserResponse> updateUser(
        @PathVariable UUID id,
        @Valid @RequestBody UpdateUserRequest body,
        HttpServletRequest request
    ) {
        return ApiResponse.success(UserResponse.from(usersService.updateUser(id, body)), RequestIds.from(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        usersService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
