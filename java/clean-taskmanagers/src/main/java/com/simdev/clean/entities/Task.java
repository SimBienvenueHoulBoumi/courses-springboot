package com.simdev.clean.entities;

import java.time.Instant;
import java.util.UUID;

public class Task {

    private String id;
    private String name;
    private String description;
    private Instant createdAt;
    private Instant updatedAt;

    public Task() {
    }

    /** Une tâche reçoit un identifiant dès sa création, avant d'être persistée. */
    public Task(String name, String description) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Task{id='" + id + "', name='" + name + "', description='" + description + "'}";
    }
}
