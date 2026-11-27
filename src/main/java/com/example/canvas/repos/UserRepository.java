package com.example.canvas.repos;

import com.example.canvas.model.User;

public interface UserRepository {
    User findByUsername(String username);
    void save(User user);
}