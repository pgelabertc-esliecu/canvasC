package com.example.canvas.repos;

import com.example.canvas.model.Drawing;

import java.util.List;

public interface DrawingRepository {
    void save(Drawing drawing);
    Drawing findById(Long id);
    List<Drawing> findAll();
    List<Drawing> findByOwner(String ownerUsername);
    void deleteById(Long id);
}