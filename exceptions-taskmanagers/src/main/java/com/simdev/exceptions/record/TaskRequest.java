package com.simdev.exceptions.record;

import jakarta.validation.constraints.NotBlank;

/**
 * Corps de la requête. Les contraintes sont vérifiées par {@code @Valid} dans le contrôleur : en
 * cas d'échec, Spring lève {@code MethodArgumentNotValidException} avant d'entrer dans le code.
 */
public record TaskRequest(@NotBlank(message = "Le nom est obligatoire") String name,
        @NotBlank(message = "La description est obligatoire") String description) {
}
