package com.saborgourmet.restaurant.controller;

import com.saborgourmet.restaurant.service.MesaService;
import com.saborgourmet.restaurant.service.ClienteService;
import com.saborgourmet.restaurant.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @Autowired
    private MesaService mesaService;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private PedidoService pedidoService;

    @GetMapping("/")
    public String home(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        String role = auth.getAuthorities().iterator().next().getAuthority();

        // Obtener estadísticas para el dashboard
        long totalMesas = mesaService.findAll().size();
        long mesasDisponibles = mesaService.findAvailableTables().size();
        long totalClientes = clienteService.findActiveClients().size();
        long pedidosActivos = pedidoService.findPedidosActivos().size();

        model.addAttribute("username", username);
        model.addAttribute("role", role);
        model.addAttribute("totalMesas", totalMesas);
        model.addAttribute("mesasDisponibles", mesasDisponibles);
        model.addAttribute("totalClientes", totalClientes);
        model.addAttribute("pedidosActivos", pedidosActivos);

        return "index";
    }
}