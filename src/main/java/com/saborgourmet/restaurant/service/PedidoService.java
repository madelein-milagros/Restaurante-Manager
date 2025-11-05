package com.saborgourmet.restaurant.service;

import com.saborgourmet.restaurant.model.*;
import com.saborgourmet.restaurant.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private MesaService mesaService;

    public List<Pedido> findAll() {
        return pedidoRepository.findAll();
    }

    public List<Pedido> findByEstado(EstadoPedido estado) {
        return pedidoRepository.findByEstado(estado);
    }

    public List<Pedido> findPedidosActivos() {
        return pedidoRepository.findPedidosActivos();
    }

    public List<Pedido> findPedidosCocina() {
        return pedidoRepository.findPedidosCocina();
    }

    public Optional<Pedido> findById(Long id) {
        return pedidoRepository.findById(id);
    }

    public Pedido save(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    public boolean cambiarEstado(Long id, EstadoPedido nuevoEstado) {
        Optional<Pedido> pedidoOpt = pedidoRepository.findById(id);
        if (pedidoOpt.isPresent()) {
            Pedido pedido = pedidoOpt.get();
            pedido.setEstado(nuevoEstado);
            pedidoRepository.save(pedido);
            return true;
        }
        return false;
    }

    public Pedido crearPedidoConMesa(Long idMesa) {
        Optional<Mesa> mesaOpt = mesaService.findById(idMesa);
        if (mesaOpt.isPresent()) {
            Mesa mesa = mesaOpt.get();
            mesa.setEstado(EstadoMesa.OCUPADA);
            mesaService.save(mesa);

            Pedido pedido = new Pedido();
            pedido.setMesa(mesa);
            return pedidoRepository.save(pedido);
        }
        throw new RuntimeException("Mesa no encontrada");
    }

    public void liberarMesaAlCerrarPedido(Pedido pedido) {
        if (pedido.getMesa() != null && pedido.getEstado() == EstadoPedido.CERRADO) {
            Mesa mesa = pedido.getMesa();
            mesa.setEstado(EstadoMesa.DISPONIBLE);
            mesaService.save(mesa);
        }
    }

}