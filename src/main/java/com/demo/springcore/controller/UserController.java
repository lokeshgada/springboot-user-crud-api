package com.demo.springcore.controller;

import com.demo.springcore.dto.UserRequest;
import com.demo.springcore.dto.UserResponse;
import com.demo.springcore.service.UserService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // POST - create user
    @PostMapping
    public UserResponse createUser(@Valid @RequestBody UserRequest request) {
        return service.createUser(request);
    }

    // GET - fetch all users
    @GetMapping
    public List<UserResponse> getAllUsers() {
        return service.getAllUsers();
    }

    // GET - fetch user by id
    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable Long id) {
        return service.getUserById(id);
    }

    // PUT - update user
    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable Long id, @RequestBody UserRequest request) {
        return service.updateUser(id, request);
    }

    @DeleteMapping("/{id}")
    public com.demo.springcore.response.ApiResponse<Void> deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return new com.demo.springcore.response.ApiResponse<>(true, "User deleted successfully", null);
    }
}
