package com.example.canvas.model;

import java.time.LocalDateTime;

public class Drawing {
    private Long id;
    private String name;
    private String shapesJson;
    private int objectCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String ownerUsername;

    public Drawing() {
    }

    public Drawing(Long id, String name, String shapesJson, int objectCount, LocalDateTime createdAt, LocalDateTime updatedAt, String ownerUsername) {
        this.id = id;
        this.name = name;
        this.shapesJson = shapesJson;
        this.objectCount = objectCount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.ownerUsername = ownerUsername;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShapesJson() {
        return shapesJson;
    }

    public void setShapesJson(String shapesJson) {
        this.shapesJson = shapesJson;
    }

    public int getObjectCount() {
        return objectCount;
    }

    public void setObjectCount(int objectCount) {
        this.objectCount = objectCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getOwnerUsername() {
        return ownerUsername;
    }

    public void setOwnerUsername(String ownerUsername) {
        this.ownerUsername = ownerUsername;
    }
}