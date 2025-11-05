package com.saborgourmet.restaurant.repository;

import com.saborgourmet.restaurant.model.Bitacora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BitacoraRepository extends JpaRepository<Bitacora, Long> {

    List<Bitacora> findByUsuarioOrderByFechaHoraDesc(String usuario);

    List<Bitacora> findByModuloOrderByFechaHoraDesc(String modulo);

    List<Bitacora> findByAccionOrderByFechaHoraDesc(String accion);

    @Query("SELECT b FROM Bitacora b WHERE b.fechaHora BETWEEN :start AND :end ORDER BY b.fechaHora DESC")
    List<Bitacora> findByFechaHoraBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT b FROM Bitacora b ORDER BY b.fechaHora DESC")
    List<Bitacora> findAllOrderByFechaHoraDesc();
}