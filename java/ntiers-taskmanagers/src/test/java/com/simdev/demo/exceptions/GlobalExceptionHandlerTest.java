package com.simdev.demo.exceptions;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void handleDomainExceptionShouldReturnBadRequestWithErrorBody() {
        DomainException ex = new DomainException(HttpStatus.BAD_REQUEST,
                "Le nom ne peux pas être vide");

        ResponseEntity<Map<String, Object>> response = handler.handleDomainException(ex);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isNotNull();
        Map<String, Object> body = response.getBody();
        assertThat(body.get("status")).isEqualTo(HttpStatus.BAD_REQUEST.value());
        assertThat(body.get("error")).isEqualTo(HttpStatus.BAD_REQUEST.getReasonPhrase());
        assertThat(body.get("message")).isEqualTo("Le nom ne peux pas être vide");
        assertThat(body.get("timestamp")).isNotNull();
    }

    @Test
    void handleDomainExceptionShouldReturnNotFoundForNotFoundStatus() {
        DomainException ex = new DomainException(HttpStatus.NOT_FOUND, "Task does not exist");

        ResponseEntity<Map<String, Object>> response = handler.handleDomainException(ex);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody().get("message")).isEqualTo("Task does not exist");
    }
}
