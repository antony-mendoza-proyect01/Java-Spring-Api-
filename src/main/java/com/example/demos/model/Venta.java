package com.example.demos.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity

public class Venta {
     @Id
     @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDate fecha;
    private String estado;
    //Relacion de muchos a  1
    @ManyToOne
    private Sucursar sucursar;
    // de 1 a muchos
    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL,
            orphanRemoval = true, fetch = FetchType.EAGER)
    private List<DetalleVenta> detalleVenta = new ArrayList<>();

    private Double total;

}
