package com.simdev.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * @EnableJpaAuditing sert à activer le mécanisme d'audit de Spring Data JPA dans le contexte
 *                    applicatif Spring.
 * 
 *                    Sans cette annotation, Spring Data n'enregistre pas les composants nécessaires
 *                    pour faire fonctionner
 * @CreatedDate et @LastModifiedDate (ainsi que @CreatedBy et @LastModifiedBy). POUR LA MISE A JOUR
 *              AUTOMATIQUE
 */
@SpringBootApplication
@EnableJpaAuditing
public class TaskmanagersApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskmanagersApplication.class, args);
    }

}
