package com.saborgourmet.restaurant.repository;

import com.saborgourmet.restaurant.model.Mesa;
import com.saborgourmet.restaurant.model.EstadoMesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MesaRepository extends JpaRepository<Mesa, Long> {
    List<Mesa> findByEstado(EstadoMesa estado);
    Optional<Mesa> findByNumero(String numero);
    List<Mesa> findByEstadoNot(EstadoMesa estado);
}