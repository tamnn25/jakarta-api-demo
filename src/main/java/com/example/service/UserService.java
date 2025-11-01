package com.example.service;

import com.example.dto.UserDTO;

import java.util.ArrayList;
import java.util.List;

public class UserService {

    // Simulated data store
    private static final List<UserDTO> users = new ArrayList<>();

    static {
        users.add(new UserDTO(1, "Alice", "alice@example.com"));
        users.add(new UserDTO(2, "Bob", "bob@example.com"));
    }

    public List<UserDTO> getAllUsers() {
        return users;
    }

    public UserDTO getUserById(int id) {
        return users.stream()
                    .filter(u -> u.getId() == id)
                    .findFirst()
                    .orElse(null);
    }

    public UserDTO addUser(UserDTO user) {
        user.setId(users.size() + 1);
        users.add(user);
        return user;
    }
}
