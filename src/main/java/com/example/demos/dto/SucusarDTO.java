package com.example.demos.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SucusarDTO {
    private long id;
    private String nombre;
    private String direccion;
}
