package com.example.demos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity

public class DetalleVenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    //Venta
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ventaId")
    private Venta venta;
    //Producto
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "productoId")
    private Producto producto;
    private Integer cantidadProducto;
    private Double precioProducto;
}
