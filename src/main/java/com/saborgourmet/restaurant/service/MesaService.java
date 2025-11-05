package com.saborgourmet.restaurant.service;

import com.saborgourmet.restaurant.model.Mesa;
import com.saborgourmet.restaurant.model.EstadoMesa;
import com.saborgourmet.restaurant.repository.MesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MesaService {

    @Autowired
    private MesaRepository mesaRepository;

    public List<Mesa> findAll() {
        return mesaRepository.findAll();
    }

    public List<Mesa> findAvailableTables() {
        return mesaRepository.findByEstado(EstadoMesa.DISPONIBLE);
    }

    public List<Mesa> findByEstado(EstadoMesa estado) {
        return mesaRepository.findByEstado(estado);
    }

    public Optional<Mesa> findById(Long id) {
        return mesaRepository.findById(id);
    }

    public Mesa save(Mesa mesa) {
        return mesaRepository.save(mesa);
    }

    public void deleteById(Long id) {
        mesaRepository.deleteById(id);
    }

    public boolean changeTableStatus(Long id, EstadoMesa nuevoEstado) {
        Optional<Mesa> mesaOpt = mesaRepository.findById(id);
        if (mesaOpt.isPresent()) {
            Mesa mesa = mesaOpt.get();
            mesa.setEstado(nuevoEstado);
            mesaRepository.save(mesa);
            return true;
        }
        return false;
    }
}