package com.example.canvas.controllers;

import com.example.canvas.model.Drawing;
import com.example.canvas.services.DrawingService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DrawController {

    @Autowired
    private DrawingService drawingService;

    @PostMapping("/guardar")
    public String guardarDibujo(@RequestParam(required = false) Long id,
                                @RequestParam(required = false) String name,
                                @RequestParam("shapesJson") String shapesJson,
                                HttpSession session) {
        String user = (String) session.getAttribute("username");
        drawingService.saveOrUpdateDrawing(id, name, shapesJson, user);
        return "redirect:/dibuixos/meus";
    }

    @GetMapping("/dibuixos/meus")
    public String misDibujos(HttpSession session, Model model) {
        String username = (String) session.getAttribute("username");
        model.addAttribute("username", username);
        model.addAttribute("dibuixos", drawingService.getUserDrawings(username));
        return "mis_dibujos";
    }

    @GetMapping("/dibuixos/tots")
    public String todosLosDibujos(HttpSession session, Model model) {
        String username = (String) session.getAttribute("username");
        model.addAttribute("username", username);
        model.addAttribute("dibuixos", drawingService.getAllDrawings());
        return "todos_dibujos";
    }

    @GetMapping("/dibuixos/{id}")
    public String verOEditar(@PathVariable Long id, HttpSession session, Model model) {
        String user = (String) session.getAttribute("username");
        Drawing drawing = drawingService.getDrawingById(id);

        if (drawing == null) {
            return "redirect:/dibuixos/meus";
        }

        model.addAttribute("drawing", drawing);
        model.addAttribute("username", user);
        return "index";
    }

    @PostMapping("/dibuixos/esborrar/{id}")
    public String borrar(@PathVariable Long id, HttpSession session) {
        String user = (String) session.getAttribute("username");
        if (!drawingService.deleteDrawing(id, user)) {
            // Enviar codi 400
        }
        return "redirect:/dibuixos/meus";
    }
}