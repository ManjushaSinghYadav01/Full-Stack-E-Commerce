package com.e_commerce.user.controller;

import com.e_commerce.user.dto.UserRequest;
import com.e_commerce.user.dto.UserResponse;
import com.e_commerce.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "Users", description = "User management APIs")
public class UserController {
    private  UserService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a user")
    public UserResponse create(@Valid @RequestBody UserRequest request) { return service.create(request); }

    @GetMapping
    @Operation(summary = "List all users")
    public List<UserResponse> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable Long id) { return service.getById(id); }

    @GetMapping("/email/{email}")
    public UserResponse getByEmail(@PathVariable String email) { return service.getByEmail(email); }

    @PutMapping("/{id}")
    public UserResponse update(@PathVariable Long id, @Valid @RequestBody UserRequest request) { return service.update(id, request); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
