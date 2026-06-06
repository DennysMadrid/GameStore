package com.ufg.gamestore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controlador para las paginas de explicacion de anotaciones JPA
 */
@Controller
@RequestMapping("/explicaciones")
public class ExplicacionController {

    @GetMapping("/onetomany")
    public String oneToMany() {
        return "explicaciones/onetomany";
    }

    @GetMapping("/manytomany")
    public String manyToMany() {
        return "explicaciones/manytomany";
    }

    @GetMapping("/github")
    public String github() {
        return "explicaciones/github";
    }
}
