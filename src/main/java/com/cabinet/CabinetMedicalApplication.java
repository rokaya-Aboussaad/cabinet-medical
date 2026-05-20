package com.cabinet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée de l'application Spring Boot.
 * Lancez cette classe pour démarrer le serveur.
 */
@SpringBootApplication
public class CabinetMedicalApplication {

    public static void main(String[] args) {
        SpringApplication.run(CabinetMedicalApplication.class, args);
    }
}
