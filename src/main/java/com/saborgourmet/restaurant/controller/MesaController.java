package com.saborgourmet.restaurant.controller;

import com.saborgourmet.restaurant.model.Mesa;
import com.saborgourmet.restaurant.model.EstadoMesa;
import com.saborgourmet.restaurant.service.MesaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/mesas")
public class MesaController {

    @Autowired
    private MesaService mesaService;

    @GetMapping
    public String listarMesas(Model model) {
        model.addAttribute("mesas", mesaService.findAll());
        model.addAttribute("estados", EstadoMesa.values());
        return "mesas/listar";
    }

    @GetMapping("/nueva")
    public String mostrarFormularioNueva(Model model) {
        model.addAttribute("mesa", new Mesa());
        model.addAttribute("estados", EstadoMesa.values());
        return "mesas/formulario";
    }

    @PostMapping("/guardar")
    public String guardarMesa(@ModelAttribute Mesa mesa) {
        mesaService.save(mesa);
        return "redirect:/mesas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Optional<Mesa> mesa = mesaService.findById(id);
        if (mesa.isPresent()) {
            model.addAttribute("mesa", mesa.get());
            model.addAttribute("estados", EstadoMesa.values());
            return "mesas/formulario";
        }
        return "redirect:/mesas";
    }

    @GetMapping("/cambiar-estado/{id}/{estado}")
    public String cambiarEstadoMesa(@PathVariable Long id, @PathVariable EstadoMesa estado) {
        mesaService.changeTableStatus(id, estado);
        return "redirect:/mesas";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarMesa(@PathVariable Long id) {
        mesaService.deleteById(id);
        return "redirect:/mesas";
    }
}