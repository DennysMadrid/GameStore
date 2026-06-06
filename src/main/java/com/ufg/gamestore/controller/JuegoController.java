package com.ufg.gamestore.controller;

import com.ufg.gamestore.model.Juego;
import com.ufg.gamestore.service.JuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador MVC para Juegos.
 *
 * URLs disponibles:
 *  GET  /juegos          -> lista todos los juegos
 *  GET  /juegos/nuevo    -> muestra formulario de creacion
 *  POST /juegos/guardar  -> guarda el juego (crear o editar)
 *  GET  /juegos/editar/{id} -> muestra formulario de edicion
 *  GET  /juegos/eliminar/{id} -> elimina el juego
 */
@Controller
@RequestMapping("/juegos")
public class JuegoController {

    @Autowired
    private JuegoService juegoService;

    // ===== LISTAR =====
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("juegos", juegoService.listarTodos());
        model.addAttribute("titulo", "Lista de Juegos");
        return "juegos/lista";
    }

    // ===== FORMULARIO CREAR =====
    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("juego", new Juego());
        model.addAttribute("titulo", "Nuevo Juego");
        model.addAttribute("accion", "Crear");
        return "juegos/formulario";
    }

    // ===== GUARDAR (Crear o Editar) =====
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Juego juego) {
        juegoService.guardar(juego);
        return "redirect:/juegos";
    }

    // ===== FORMULARIO EDITAR =====
    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Juego juego = juegoService.buscarPorId(id);
        model.addAttribute("juego", juego);
        model.addAttribute("titulo", "Editar Juego");
        model.addAttribute("accion", "Actualizar");
        return "juegos/formulario";
    }

    // ===== ELIMINAR =====
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        juegoService.eliminar(id);
        return "redirect:/juegos";
    }
}
