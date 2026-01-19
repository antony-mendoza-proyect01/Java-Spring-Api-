package com.example.demos.service;

import com.example.demos.dto.VentaDTO;

import java.util.List;

public interface IVentaService {
    List<VentaDTO> obtenerVenta();
    VentaDTO crearVenta(VentaDTO ventaDto);
    VentaDTO actualizarVenta(long id,VentaDTO ventaDto);
    void eliminarVenta(long id);
}
