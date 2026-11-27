package com.example.canvas.repos;

import com.example.canvas.model.Drawing;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DrawingRepositoryImpl implements DrawingRepository {

    private final List<Drawing> drawings = new ArrayList<>();
    private Long nextId = 1L;

    @Override
    public void save(Drawing drawing) {
        if (drawing.getId() == null) {
            drawing.setId(nextId);
            nextId++;
            drawings.add(drawing);
        } else {
            for (int i = 0; i < drawings.size(); i++) {
                if (drawings.get(i).getId().equals(drawing.getId())) {
                    drawings.set(i, drawing);
                    return;
                }
            }
        }
    }

    @Override
    public Drawing findById(Long id) {
        for (Drawing d : drawings) {
            if (d.getId().equals(id)) {
                return d;
            }
        }
        return null;
    }

    @Override
    public List<Drawing> findAll() {
        return new ArrayList<>(drawings);
    }

    @Override
    public List<Drawing> findByOwner(String ownerUsername) {
        List<Drawing> result = new ArrayList<>();
        for ( Drawing draw : drawings) {
            if (draw.getOwnerUsername().equals(ownerUsername)) {
                result.add(draw);
            }
        }
        return result;
    }

    @Override
    public void deleteById(Long id) {
        for (int i = 0; i < drawings.size(); i++) {
            if (drawings.get(i).getId().equals(id)) {
                drawings.remove(i);
                return;
            }
        }
    }
}