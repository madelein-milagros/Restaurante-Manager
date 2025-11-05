package com.saborgourmet.restaurant.controller;
import com.saborgourmet.restaurant.model.Cliente;
import com.saborgourmet.restaurant.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public String listarClientes(Model model) {
        model.addAttribute("clientes", clienteService.findActiveClients());
        return "clientes/listar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/formulario";
    }

    @PostMapping("/guardar")
    public String guardarCliente(@Valid @ModelAttribute Cliente cliente,
                                 BindingResult result, Model model) {

        if (result.hasErrors()) {
            return "clientes/formulario";
        }

        // Validar DNI único
        if (clienteService.existsByDni(cliente.getDni()) &&
                (cliente.getIdCliente() == null ||
                        !clienteService.findByDni(cliente.getDni()).get().getIdCliente().equals(cliente.getIdCliente()))) {
            result.rejectValue("dni", "error.cliente", "El DNI ya está registrado");
            return "clientes/formulario";
        }

        clienteService.save(cliente);
        return "redirect:/clientes";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Optional<Cliente> cliente = clienteService.findById(id);
        if (cliente.isPresent()) {
            model.addAttribute("cliente", cliente.get());
            return "clientes/formulario";
        }
        return "redirect:/clientes";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable Long id) {
        Optional<Cliente> cliente = clienteService.findById(id);
        if (cliente.isPresent()) {
            Cliente clienteObj = cliente.get();
            clienteObj.setEstado(false); // Cambiar estado a inactivo
            clienteService.save(clienteObj);
        }
        return "redirect:/clientes";
    }
}