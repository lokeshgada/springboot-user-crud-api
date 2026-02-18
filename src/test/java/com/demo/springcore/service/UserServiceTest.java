package com.demo.springcore.service;

import com.demo.springcore.dto.UserRequest;
import com.demo.springcore.dto.UserResponse;
import com.demo.springcore.entity.User;
import com.demo.springcore.exception.ResourceNotFoundException;
import com.demo.springcore.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createUser_shouldSaveAndReturnResponse() {
        // Arrange
        UserRequest request = new UserRequest();
        request.setName("Lokesh");
        request.setEmail("lokesh@gmail.com");

        User saved = new User();
        saved.setName("Lokesh");
        saved.setEmail("lokesh@gmail.com");
        // simulate DB generated ID
        // (your entity has @GeneratedValue, so DB gives ID)
        try {
            // if your entity has setId method, use it:
            // saved.setId(1L);
            // If no setId exists, it's okay—test will still work without checking id exact value.
        } catch (Exception ignored) {}

        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User u = invocation.getArgument(0);
            // fake ID for test (only if setId exists)
            try { u.getClass().getMethod("setId", Long.class).invoke(u, 1L); } catch (Exception ignored) {}
            return u;
        });

        // Act
        UserResponse response = userService.createUser(request);

        // Assert
        assertNotNull(response);
        assertEquals("Lokesh", response.getName());
        assertEquals("lokesh@gmail.com", response.getEmail());

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void getUserById_shouldReturnUser_whenFound() {
        // Arrange
        User user = new User();
        user.setName("Lokesh");
        user.setEmail("lokesh@gmail.com");
        try { user.getClass().getMethod("setId", Long.class).invoke(user, 1L); } catch (Exception ignored) {}

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        // Act
        UserResponse response = userService.getUserById(1L);

        // Assert
        assertNotNull(response);
        assertEquals("Lokesh", response.getName());
        assertEquals("lokesh@gmail.com", response.getEmail());

        verify(userRepository, times(1)).findById(1L);
    }

    @Test
    void getUserById_shouldThrowException_whenNotFound() {
        // Arrange
        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        // Act + Assert
        assertThrows(ResourceNotFoundException.class, () -> userService.getUserById(999L));

        verify(userRepository, times(1)).findById(999L);
    }
}
