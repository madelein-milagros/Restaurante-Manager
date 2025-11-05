package com.saborgourmet.restaurant.dto;

import java.util.ArrayList;
import java.util.List;

public class PedidoFormDTO {
    private Long idMesa;
    private Long idCliente;
    private String observaciones;
    private List<DetallePedidoDTO> detalles = new ArrayList<>();

    // Getters y Setters
    public Long getIdMesa() { return idMesa; }
    public void setIdMesa(Long idMesa) { this.idMesa = idMesa; }

    public Long getIdCliente() { return idCliente; }
    public void setIdCliente(Long idCliente) { this.idCliente = idCliente; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public List<DetallePedidoDTO> getDetalles() { return detalles; }
    public void setDetalles(List<DetallePedidoDTO> detalles) { this.detalles = detalles; }
}