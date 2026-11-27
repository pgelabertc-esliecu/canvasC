package com.example.canvas.controllers;

import com.example.canvas.services.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private UserService loginService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String loginPost(@RequestParam String username, @RequestParam String password, Model model, HttpSession session) {
        if (loginService.checkLogin(username, password)) {
            session.setAttribute("username", username);
            return "redirect:/index";
        }

        model.addAttribute("message", "Usuari o contrasenya incorrectes");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String mostrarRegistro() {
        return "register";
    }

    @PostMapping("/register")
    public String procesarRegistro(@RequestParam String username,
                                   @RequestParam String password,
                                   Model model) {
        String error = loginService.registerUser(username, password);
        if (error != null) {
            model.addAttribute("error", error);
            return "register";
        }
        model.addAttribute("message", "Usuari registrat correctament.");
        return "login";
    }
}