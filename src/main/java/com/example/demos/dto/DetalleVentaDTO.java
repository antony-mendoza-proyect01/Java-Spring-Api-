package com.example.demos.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class DetalleVentaDTO {
    private long id;
    private String nombreProducto;
    private int cantidadProducto;
    private double precio;
    private double subtotal;
}
