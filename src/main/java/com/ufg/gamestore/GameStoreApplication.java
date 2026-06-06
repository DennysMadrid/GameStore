package com.ufg.gamestore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal - Punto de entrada de la aplicacion Spring Boot
 *
 * @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
 *
 * Al ejecutar, Hibernate lee las entidades (@Entity) y genera/actualiza
 * las tablas automaticamente gracias a: spring.jpa.hibernate.ddl-auto=update
 */
@SpringBootApplication
public class GameStoreApplication {
    public static void main(String[] args) {
        SpringApplication.run(GameStoreApplication.class, args);
    }
}
