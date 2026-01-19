package com.example.demos.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class VentaDTO {
    //Datos de venta
    private long id;
    private LocalDate fecha;
    private String estado;

    //Datos de la sucursal
    private Long idSucursal;

    //Lista de detalle
    private List<DetalleVentaDTO> detalleVenta;

    //Total de la venta
    private Double total;
}
