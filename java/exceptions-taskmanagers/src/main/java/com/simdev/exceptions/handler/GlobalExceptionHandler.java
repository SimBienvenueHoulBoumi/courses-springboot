package com.simdev.exceptions.handler;

import com.simdev.exceptions.exception.DuplicateTaskException;
import com.simdev.exceptions.exception.TaskNotFoundException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Point unique de traduction des erreurs en réponses HTTP. Chaque réponse suit le format
 * ProblemDetail (RFC 9457), au type application/problem+json.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(TaskNotFoundException.class)
    public ProblemDetail handleNotFound(TaskNotFoundException ex) {
        return problem(HttpStatus.NOT_FOUND, "Tâche introuvable", ex.getMessage());
    }

    @ExceptionHandler(DuplicateTaskException.class)
    public ProblemDetail handleDuplicate(DuplicateTaskException ex) {
        return problem(HttpStatus.CONFLICT, "Conflit", ex.getMessage());
    }

    /** Erreurs de validation : on renvoie le détail champ par champ. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        ProblemDetail problem = problem(HttpStatus.BAD_REQUEST, "Requête invalide",
                "Certains champs sont invalides");
        problem.setProperty("errors", errors);
        return problem;
    }

    /** JSON mal formé ou type inattendu. */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail handleUnreadable(HttpMessageNotReadableException ex) {
        return problem(HttpStatus.BAD_REQUEST, "Corps illisible",
                "Le corps de la requête n'est pas un JSON valide");
    }

    /**
     * Filet de sécurité. On journalise le détail côté serveur, mais on ne l'envoie jamais au client
     * (un message d'exception peut révéler l'intérieur de l'application).
     */
    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpected(Exception ex) {
        log.error("Erreur inattendue", ex);
        return problem(HttpStatus.INTERNAL_SERVER_ERROR, "Erreur interne",
                "Une erreur inattendue est survenue");
    }

    private ProblemDetail problem(HttpStatus status, String title, String detail) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setTitle(title);
        return problem;
    }
}
