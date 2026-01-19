package com.tutorialt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Main application class for TutorialT backend
 * Modular monolithic architecture with async processing support
 */
@SpringBootApplication
@EnableAsync
public class TutorialTApplication {

    public static void main(String[] args) {
        SpringApplication.run(TutorialTApplication.class, args);
    }
}
