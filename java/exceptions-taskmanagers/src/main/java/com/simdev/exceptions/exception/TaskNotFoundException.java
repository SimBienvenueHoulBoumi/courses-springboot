package com.simdev.exceptions.exception;

/** Levée quand une tâche demandée n'existe pas. Traduite en HTTP 404. */
public class TaskNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public TaskNotFoundException(String id) {
        super("Tâche introuvable : " + id);
    }
}
