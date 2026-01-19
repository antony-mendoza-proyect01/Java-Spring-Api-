package com.example.demos.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoDTO {
    private long id;
    private String nombre;
    private String categoria;
    private Double precio;
    private int cantidad;
}
