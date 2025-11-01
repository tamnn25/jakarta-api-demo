package com.example.service;

import com.example.dao.UserDao;
import com.example.dto.UserDTO;

import java.util.List;

public class UserService {

    private final UserDao dao = new UserDao();

    public List<UserDTO> getAllUsers() {
        return dao.getAll();
    }

    public UserDTO getUserById(int id) {
        return dao.getById(id);
    }

    public UserDTO addUser(UserDTO user) {
        return dao.add(user);
    }

    public boolean deleteUser(int id) {
        return dao.delete(id);
    }

    public UserDTO updateUser(int id, UserDTO user) {
        return dao.update(id, user);
    }

    public UserDTO register(UserDTO user) {
        // DAO will hash password
        return dao.add(user);
    }

    public UserDTO login(String email, String password) {
        if (dao.authenticate(email, password)) {
            UserDTO user = dao.getByEmail(email);
            user.setPassword(null); // don't expose password
            return user;
        }
        return null;
    }
}
