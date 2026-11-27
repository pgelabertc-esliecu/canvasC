package com.example.canvas.controllers;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/", "/index"})
    public String index(HttpSession session, Model model) {
        model.addAttribute("username", session.getAttribute("username"));
        return "index";
    }
}