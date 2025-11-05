package com.saborgourmet.restaurant.repository;

import com.saborgourmet.restaurant.model.Pedido;
import com.saborgourmet.restaurant.model.EstadoPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByEstado(EstadoPedido estado);
    List<Pedido> findByMesaIdMesa(Long idMesa);

    @Query("SELECT p FROM Pedido p WHERE p.estado IN ('PENDIENTE', 'EN_PREPARACION') ORDER BY p.fechaHora ASC")
    List<Pedido> findPedidosActivos();

    @Query("SELECT p FROM Pedido p WHERE p.estado = 'EN_PREPARACION' ORDER BY p.fechaHora ASC")
    List<Pedido> findPedidosCocina();


}