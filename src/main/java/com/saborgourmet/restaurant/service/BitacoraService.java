package com.saborgourmet.restaurant.service;

import com.saborgourmet.restaurant.model.Bitacora;
import com.saborgourmet.restaurant.repository.BitacoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BitacoraService {

    @Autowired
    private BitacoraRepository bitacoraRepository;

    public void registrarAccion(String usuario, String accion, String modulo, String descripcion) {
        Bitacora bitacora = new Bitacora(usuario, accion, modulo, descripcion);
        bitacoraRepository.save(bitacora);
    }

    public List<Bitacora> obtenerTodasLasAcciones() {
        return bitacoraRepository.findAllOrderByFechaHoraDesc();
    }

    public List<Bitacora> obtenerAccionesPorUsuario(String usuario) {
        return bitacoraRepository.findByUsuarioOrderByFechaHoraDesc(usuario);
    }

    public List<Bitacora> obtenerAccionesPorModulo(String modulo) {
        return bitacoraRepository.findByModuloOrderByFechaHoraDesc(modulo);
    }

    public List<Bitacora> obtenerAccionesPorRangoDeFechas(LocalDateTime inicio, LocalDateTime fin) {
        return bitacoraRepository.findByFechaHoraBetween(inicio, fin);
    }
}