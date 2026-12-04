package com.simdev.clean;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class CleanTaskmanagersApplication {

    public static void main(String[] args) {
        SpringApplication.run(CleanTaskmanagersApplication.class, args);
    }
}
