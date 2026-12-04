package com.simdev.exceptions.handler;

import static org.assertj.core.api.Assertions.assertThat;

import com.simdev.exceptions.exception.DuplicateTaskException;
import com.simdev.exceptions.exception.TaskNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

/**
 * TEST UNITAIRE du gestionnaire : on appelle directement les méthodes de traduction et on vérifie
 * le statut HTTP et le contenu de la réponse.
 */
class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void notFoundIsTranslatedTo404() {
        ProblemDetail problem = handler.handleNotFound(new TaskNotFoundException("t1"));

        assertThat(problem.getStatus()).isEqualTo(HttpStatus.NOT_FOUND.value());
        assertThat(problem.getTitle()).isEqualTo("Tâche introuvable");
        assertThat(problem.getDetail()).contains("t1");
    }

    @Test
    void duplicateIsTranslatedTo409() {
        ProblemDetail problem = handler.handleDuplicate(new DuplicateTaskException("Pain"));

        assertThat(problem.getStatus()).isEqualTo(HttpStatus.CONFLICT.value());
    }

    @Test
    void unexpectedErrorDoesNotLeakInternalMessage() {
        ProblemDetail problem = handler
                .handleUnexpected(new IllegalStateException("secret interne"));

        assertThat(problem.getStatus()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR.value());
        assertThat(problem.getDetail()).doesNotContain("secret interne");
    }
}
