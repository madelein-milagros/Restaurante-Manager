package com.saborgourmet.restaurant.controller;

import com.saborgourmet.restaurant.dto.PedidoFormDTO;
import com.saborgourmet.restaurant.model.*;
import com.saborgourmet.restaurant.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private MesaService mesaService;

    @GetMapping
    public String listarPedidos(Model model) {
        model.addAttribute("pedidos", pedidoService.findPedidosActivos());
        model.addAttribute("estados", EstadoPedido.values());
        return "pedidos/listar";
    }

    @GetMapping("/cocina")
    public String listarPedidosCocina(Model model) {
        model.addAttribute("pedidos", pedidoService.findPedidosCocina());
        return "pedidos/cocina";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("pedidoForm", new PedidoFormDTO());
        model.addAttribute("mesasDisponibles", mesaService.findAvailableTables());
        model.addAttribute("clientes", clienteService.findActiveClients());
        return "pedidos/formulario";
    }

    @GetMapping("/nuevo/mesa/{idMesa}")
    public String mostrarFormularioDesdeMesa(@PathVariable Long idMesa, Model model) {
        PedidoFormDTO pedidoForm = new PedidoFormDTO();
        pedidoForm.setIdMesa(idMesa);

        model.addAttribute("pedidoForm", pedidoForm);
        model.addAttribute("mesasDisponibles", mesaService.findAvailableTables());
        model.addAttribute("clientes", clienteService.findActiveClients());
        return "pedidos/formulario";
    }

    @PostMapping("/guardar")
    public String guardarPedido(@ModelAttribute PedidoFormDTO pedidoForm, Model model) {
        try {
            Pedido pedido = new Pedido();

            // Asignar mesa
            if (pedidoForm.getIdMesa() != null) {
                Optional<Mesa> mesa = mesaService.findById(pedidoForm.getIdMesa());
                mesa.ifPresent(pedido::setMesa);
            }

            // Asignar cliente si existe
            if (pedidoForm.getIdCliente() != null) {
                Optional<Cliente> cliente = clienteService.findById(pedidoForm.getIdCliente());
                cliente.ifPresent(pedido::setCliente);
            }

            pedido.setObservaciones(pedidoForm.getObservaciones());

            // Agregar detalles (simulados por ahora)
            pedidoForm.getDetalles().forEach(detalleDTO -> {
                if (detalleDTO.getCantidad() != null && detalleDTO.getCantidad() > 0) {
                    DetallePedido detalle = new DetallePedido(
                            detalleDTO.getNombrePlato(),
                            detalleDTO.getPrecioUnitario(),
                            detalleDTO.getCantidad()
                    );
                    pedido.agregarDetalle(detalle);
                }
            });

            pedidoService.save(pedido);
            return "redirect:/pedidos";

        } catch (Exception e) {
            model.addAttribute("error", "Error al guardar el pedido: " + e.getMessage());
            model.addAttribute("mesasDisponibles", mesaService.findAvailableTables());
            model.addAttribute("clientes", clienteService.findActiveClients());
            return "pedidos/formulario";
        }
    }

    @GetMapping("/cambiar-estado/{id}/{estado}")
    public String cambiarEstadoPedido(@PathVariable Long id, @PathVariable EstadoPedido estado) {
        if (estado == EstadoPedido.CERRADO) {
            Optional<Pedido> pedidoOpt = pedidoService.findById(id);
            pedidoOpt.ifPresent(pedidoService::liberarMesaAlCerrarPedido);
        }

        pedidoService.cambiarEstado(id, estado);
        return "redirect:/pedidos";
    }

    @GetMapping("/detalles/{id}")
    public String verDetallesPedido(@PathVariable Long id, Model model) {
        Optional<Pedido> pedido = pedidoService.findById(id);
        if (pedido.isPresent()) {
            model.addAttribute("pedido", pedido.get());
            return "pedidos/detalles";
        }
        return "redirect:/pedidos";
    }
}