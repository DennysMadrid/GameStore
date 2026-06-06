package com.ufg.gamestore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador principal: redirige / hacia /juegos
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "redirect:/juegos";
    }
}
