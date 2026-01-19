package com.example.demos.service;

import com.example.demos.dto.ProductoDTO;
import com.example.demos.exception.NotFoundException;
import com.example.demos.mapper.Mapper;
import com.example.demos.model.Producto;
import com.example.demos.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ProductoService  implements IProductoService{

    @Autowired
    private ProductoRepository _productoRepository;

    @Override
    public List<ProductoDTO> traerProductos() {
        return _productoRepository.findAll().stream().map(Mapper::poDTO).toList();
    }

    @Override
    public  ProductoDTO crearProducto(ProductoDTO productoDto) {
        Producto prod = Producto.builder()
                .nombre(productoDto.getNombre())
                .categoria(productoDto.getCategoria())
                .precio(productoDto.getPrecio())
                .build();
        return Mapper.poDTO(_productoRepository.save(prod));
    }

    @Override
    public ProductoDTO actualizarProducto(long id, ProductoDTO productoDto) {
        Producto prod = _productoRepository.findById(id)
                //clases para organizar mensajes
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        prod.setNombre(productoDto.getNombre());
        prod.setCategoria(productoDto.getCategoria());
        prod.setPrecio(productoDto.getPrecio());

        return Mapper.poDTO(_productoRepository.save(prod));
    }

    @Override
    public void eliminarProducto(long id) {
        if(!_productoRepository.existsById(id)){
            throw new NotFoundException("Producto no encontrado para eliminar");
        }
        _productoRepository.deleteById(id);
    }
}
