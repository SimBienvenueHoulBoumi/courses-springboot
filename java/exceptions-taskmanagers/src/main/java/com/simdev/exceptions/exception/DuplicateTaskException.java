package com.simdev.exceptions.exception;

/** Levée quand une tâche porte déjà ce nom. Traduite en HTTP 409 (conflit). */
public class DuplicateTaskException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public DuplicateTaskException(String name) {
        super("Une tâche nommée « " + name + " » existe déjà");
    }
}
