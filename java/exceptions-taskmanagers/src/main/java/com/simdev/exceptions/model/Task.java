package com.simdev.exceptions.model;

/** Tâche en mémoire. Un record est immuable et simple à tester. */
public record Task(String id, String name, String description) {
}
