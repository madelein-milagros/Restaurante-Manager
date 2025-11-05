package com.saborgourmet.restaurant.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bitacora")
public class Bitacora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBitacora;

    private String usuario;

    private String accion;

    private String modulo;

    private String descripcion;

    private LocalDateTime fechaHora;

    private String ipAddress;

    // Constructores
    public Bitacora() {
        this.fechaHora = LocalDateTime.now();
    }

    public Bitacora(String usuario, String accion, String modulo, String descripcion) {
        this();
        this.usuario = usuario;
        this.accion = accion;
        this.modulo = modulo;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public Long getIdBitacora() { return idBitacora; }
    public void setIdBitacora(Long idBitacora) { this.idBitacora = idBitacora; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getAccion() { return accion; }
    public void setAccion(String accion) { this.accion = accion; }

    public String getModulo() { return modulo; }
    public void setModulo(String modulo) { this.modulo = modulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
}