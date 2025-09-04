package com.example.userapi.controller;

import com.example.userapi.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private Map<Long, User> userDB = new HashMap<>();
    private Long userIdCounter = 1L;

    @GetMapping
    public Collection<User> getAllUsers() {
        return userDB.values();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userDB.get(id);
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        user.setId(userIdCounter++);
        userDB.put(user.getId(), user);
        return user;
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userDB.remove(id);
    }
}
