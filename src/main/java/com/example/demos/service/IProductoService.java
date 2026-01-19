package com.example.demos.service;


import com.example.demos.dto.ProductoDTO;

import java.util.List;

public interface IProductoService  {

    List<ProductoDTO> traerProductos();
    ProductoDTO crearProducto(ProductoDTO productoDto);
    ProductoDTO actualizarProducto(long id,ProductoDTO productoDto);
    void eliminarProducto(long id);
}
