package com.saborgourmet.restaurant.controller;

import com.saborgourmet.restaurant.model.Bitacora;
import com.saborgourmet.restaurant.service.BitacoraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Controller
@RequestMapping("/admin/bitacora")
@PreAuthorize("hasRole('ADMIN')")
public class BitacoraController {

    @Autowired
    private BitacoraService bitacoraService;

    @GetMapping
    public String listarBitacora(Model model,
                                 @RequestParam(required = false) String usuario,
                                 @RequestParam(required = false) String modulo,
                                 @RequestParam(required = false) LocalDate fechaInicio,
                                 @RequestParam(required = false) LocalDate fechaFin) {

        List<Bitacora> bitacoras;

        if (usuario != null && !usuario.isEmpty()) {
            bitacoras = bitacoraService.obtenerAccionesPorUsuario(usuario);
        } else if (modulo != null && !modulo.isEmpty()) {
            bitacoras = bitacoraService.obtenerAccionesPorModulo(modulo);
        } else if (fechaInicio != null && fechaFin != null) {
            LocalDateTime inicio = fechaInicio.atStartOfDay();
            LocalDateTime fin = fechaFin.atTime(LocalTime.MAX);
            bitacoras = bitacoraService.obtenerAccionesPorRangoDeFechas(inicio, fin);
        } else {
            bitacoras = bitacoraService.obtenerTodasLasAcciones();
        }

        model.addAttribute("bitacoras", bitacoras);
        return "admin/bitacora";
    }
}