package com.ufg.gamestore.controller;

import com.ufg.gamestore.model.Jugador;
import com.ufg.gamestore.service.JugadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador MVC para Jugadores.
 *
 * URLs:
 *  GET  /jugadores              -> lista todos
 *  GET  /jugadores/nuevo        -> formulario crear
 *  POST /jugadores/guardar      -> guardar (crear o editar)
 *  GET  /jugadores/editar/{id}  -> formulario editar
 *  GET  /jugadores/eliminar/{id}-> eliminar
 */
@Controller
@RequestMapping("/jugadores")
public class JugadorController {

    @Autowired
    private JugadorService jugadorService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("jugadores", jugadorService.listarTodos());
        model.addAttribute("titulo", "Lista de Jugadores");
        return "jugadores/lista";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("jugador", new Jugador());
        model.addAttribute("titulo", "Nuevo Jugador");
        model.addAttribute("accion", "Crear");
        return "jugadores/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Jugador jugador) {
        jugadorService.guardar(jugador);
        return "redirect:/jugadores";
    }

    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Jugador jugador = jugadorService.buscarPorId(id);
        model.addAttribute("jugador", jugador);
        model.addAttribute("titulo", "Editar Jugador");
        model.addAttribute("accion", "Actualizar");
        return "jugadores/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        jugadorService.eliminar(id);
        return "redirect:/jugadores";
    }
}
