package com.example.ecommerceapi.controller;

import com.example.ecommerceapi.entity.User;
import com.example.ecommerceapi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    List<User> findAll() {
        return userService.findAll();
    }

    /**
     * Tìm user theo Id
     */
    @GetMapping("/{userId}")
    User findUserById(@PathVariable String userId) {
        return userService.findUserById(userId);
    }

    @PostMapping("/createUser")
    User createUser(@RequestBody @Valid User userRequest) {
        return userService.create(userRequest);
    }

    @PutMapping("/{userId}")
    User updateUser(@PathVariable String userId, @RequestBody User userRequest) {
        return userService.updateUser(userId, userRequest);
    }

    @DeleteMapping("/{userId}")
    boolean deleteUser(@PathVariable String userId) {
        return userService.deleteUser(userId);
    }

}
