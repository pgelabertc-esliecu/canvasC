package com.example.canvas.services;

import com.example.canvas.model.Drawing;
import com.example.canvas.repos.DrawingRepository;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Service
public class DrawingService {

    @Autowired
    private DrawingRepository drawingRepository;

    private final Gson gson = new Gson();
    private final Random random = new Random();

    public void saveOrUpdateDrawing(Long id, String name, String shapesJson, String ownerUsername) {
        int count = countShapes(shapesJson);
        LocalDateTime now = LocalDateTime.now();

        String finalName = name;
        if (finalName == null || finalName.trim().isEmpty()) {
            finalName = "Dibuix-" + (1000 + random.nextInt(9000));
        } else {
            finalName = finalName.trim();
        }

        if (id != null) {
            Drawing existing = drawingRepository.findById(id);
            if (existing != null) {
                if (existing.getOwnerUsername().equals(ownerUsername)) {
                    existing.setName(finalName);
                    existing.setShapesJson(shapesJson);
                    existing.setObjectCount(count);
                    existing.setUpdatedAt(now);
                    drawingRepository.save(existing);
                }
                return;
            }
        }

        Drawing newDrawing = new Drawing(null, finalName, shapesJson, count, now, now, ownerUsername);
        drawingRepository.save(newDrawing);
    }

    private int countShapes(String shapesJson) {
        if (shapesJson == null || shapesJson.isEmpty()) {
            return 0;
        }
        if (shapesJson.trim().startsWith("{")) {
            Map mapa = gson.fromJson(shapesJson, java.util.Map.class);
            if (mapa != null && mapa.get("shapes") instanceof List) {
                return ((List) mapa.get("shapes")).size();
            }
            return 0;
        }
        List lista = gson.fromJson(shapesJson, List.class);
        if (lista != null) {
            return lista.size();
        }
        return 0;
    }

    public Drawing getDrawingById(Long id) {
        return drawingRepository.findById(id);
    }

    public List<Drawing> getUserDrawings(String username) {
        return drawingRepository.findByOwner(username);
    }

    public List<Drawing> getAllDrawings() {
        return drawingRepository.findAll();
    }

    public boolean deleteDrawing(Long id, String username) {
        Drawing existing = drawingRepository.findById(id);
        if (existing != null && existing.getOwnerUsername().equals(username)) {
            drawingRepository.deleteById(id);
            return true;
        }
        return false;
    }
}