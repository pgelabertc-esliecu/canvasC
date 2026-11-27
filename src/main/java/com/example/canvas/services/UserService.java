package com.example.canvas.services;

import com.example.canvas.model.User;
import com.example.canvas.repos.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public boolean checkLogin(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        User u = userRepository.findByUsername(username);
        if (u == null) {
            return false;
        }
        return password.equals(u.getPassword());
    }

    public String registerUser(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            return "El usuari és obligatori.";
        }
        if (password == null || password.length() < 5) {
            return "La contrasenya ha de tenir 5 caràcters o mes.";
        }
        if (userRepository.findByUsername(username.trim()) != null) {
            return "Aquest nom d'usuari ja està registrat.";
        }

        User newUser = new User(username.trim(), password);
        userRepository.save(newUser);
        return null;
    }
}