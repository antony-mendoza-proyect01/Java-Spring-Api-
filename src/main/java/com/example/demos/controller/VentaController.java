package com.example.demos.controller;

import com.example.demos.dto.VentaDTO;
import com.example.demos.service.IVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/ventas")
public class VentaController {

    @Autowired
    private IVentaService ventaService;

    @GetMapping
    public ResponseEntity<List<VentaDTO>> getVenta(){
        return ResponseEntity.ok(ventaService.obtenerVenta());
    }

    @PostMapping
    public ResponseEntity<VentaDTO> createVenta(@RequestBody VentaDTO ventaDto){
        VentaDTO creado = ventaService.crearVenta(ventaDto);
        return ResponseEntity.created(URI.create("/api/ventas/" + creado.getId())).body(creado);
    }
    @PutMapping("/put/{id}")
    public VentaDTO updateVenta(@PathVariable Long id, @RequestBody VentaDTO ventaDto){
        return ventaService.actualizarVenta(id,ventaDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVenta(@PathVariable Long id){
        ventaService.eliminarVenta(id);
        return ResponseEntity.noContent().build();
    }


}
