package com.simdev.demo.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DomainException.class)
    public ResponseEntity<Map<String, Object>> handleDomainException(DomainException ex) {
        Map<String, Object> body = Map.of("timestamp", Instant.now().toString(), "status",
                ex.getStatus().value(), "error", ex.getStatus().getReasonPhrase(), "message",
                ex.getMessage());
        return ResponseEntity.status(ex.getStatus()).body(body);
    }
}
