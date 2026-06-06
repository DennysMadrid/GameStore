package com.ufg.gamestore.service;

import com.ufg.gamestore.model.Torneo;
import com.ufg.gamestore.repository.TorneoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TorneoService {

    @Autowired
    private TorneoRepository torneoRepository;

    public List<Torneo> listarTodos() {
        return torneoRepository.findAll();
    }

    public Torneo buscarPorId(Long id) {
        return torneoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Torneo no encontrado con ID: " + id));
    }

    public Torneo guardar(Torneo torneo) {
        return torneoRepository.save(torneo);
    }

    public void eliminar(Long id) {
        torneoRepository.deleteById(id);
    }
}
