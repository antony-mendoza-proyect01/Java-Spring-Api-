package com.example.demos.controller;

import com.example.demos.dto.ProductoDTO;
import com.example.demos.service.IProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/productos")
public class ProductoController {


    @Autowired
    private  IProductoService productoService;

    @GetMapping("/")
    public String home() {
        return "redirect:/swagger-ui.html";
    }
    @GetMapping
    public ResponseEntity<List<ProductoDTO>> getProduct(){
        return ResponseEntity.ok(productoService.traerProductos());
    }

    @PostMapping
    public ResponseEntity<ProductoDTO> createProduct(@RequestBody ProductoDTO productoDto){
      ProductoDTO creado =  productoService.crearProducto(productoDto);

      return ResponseEntity.created(URI.create("/api/productos" + creado.getId())).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> updateProduct(@PathVariable Long id, @RequestBody ProductoDTO productoDto){
        return ResponseEntity.ok(productoService.actualizarProducto(id,productoDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}
