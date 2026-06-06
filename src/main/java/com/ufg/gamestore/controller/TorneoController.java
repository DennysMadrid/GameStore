package com.ufg.gamestore.controller;

import com.ufg.gamestore.model.Torneo;
import com.ufg.gamestore.service.TorneoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/torneos")
public class TorneoController {

    @Autowired
    private TorneoService torneoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("torneos", torneoService.listarTodos());
        model.addAttribute("titulo", "Lista de Torneos");
        return "torneos/lista";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("torneo", new Torneo());
        return "torneos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Torneo torneo) {
        torneoService.guardar(torneo);
        return "redirect:/torneos";
    }

    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("torneo", torneoService.buscarPorId(id));
        return "torneos/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        torneoService.eliminar(id);
        return "redirect:/torneos";
    }
}
