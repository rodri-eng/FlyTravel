package com.project.flytravel.controller;

import com.project.flytravel.dto.NewIdDTO;
import com.project.flytravel.dto.RegisterUserDTO;
import com.project.flytravel.model.User;
import com.project.flytravel.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<NewIdDTO> register(@Valid @RequestBody RegisterUserDTO newUser) {
        try {
            User savedUser = userService.registerUser(newUser);
            return ResponseEntity.status(org.springframework.http.HttpStatus.CREATED)
                    .body(new NewIdDTO(savedUser.getId().toString()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }
}
