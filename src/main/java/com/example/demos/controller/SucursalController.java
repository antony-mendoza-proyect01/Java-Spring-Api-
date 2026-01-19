package com.example.demos.controller;

import com.example.demos.dto.ProductoDTO;
import com.example.demos.dto.SucusarDTO;
import com.example.demos.service.ISucursalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/sucursales")
public class SucursalController {

    @Autowired
    private ISucursalService sucursalService;

    @GetMapping
    public ResponseEntity<List<SucusarDTO>> getSucursales(){
        return ResponseEntity.ok(sucursalService.traerSucursales());
    }

    @PostMapping
    public ResponseEntity<SucusarDTO> createSucursal(@RequestBody SucusarDTO sucursalDto){
        SucusarDTO creado =  sucursalService.crearSucursal(sucursalDto);
        return ResponseEntity.created(URI.create("/api/sucursales" + creado.getId())).body(creado);
    }

    @PutMapping("/put/{id}")
    public ResponseEntity<SucusarDTO> updateSucursal(@PathVariable Long id, @RequestBody SucusarDTO sucursalDto){
        return ResponseEntity.ok(sucursalService.actualizarSucursal(id,sucursalDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSucursal(@PathVariable Long id){
        sucursalService.eliminarSucursal(id);
        return ResponseEntity.noContent().build();
    }
}
