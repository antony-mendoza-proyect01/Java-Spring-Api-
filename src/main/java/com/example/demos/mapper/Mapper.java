package com.example.demos.mapper;

import com.example.demos.dto.DetalleVentaDTO;
import com.example.demos.dto.ProductoDTO;
import com.example.demos.dto.SucusarDTO;
import com.example.demos.dto.VentaDTO;
import com.example.demos.model.Producto;
import com.example.demos.model.Sucursar;
import com.example.demos.model.Venta;

import java.util.stream.Collectors;

public class Mapper {

    //Mapeo de productos a ProductoDTO
    public static ProductoDTO poDTO(Producto p){
        if (p == null) return null;

        return ProductoDTO.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .categoria(p.getCategoria())
                .precio(p.getPrecio())
                .cantidad(p.getCantidad())
                .build();
    }
    //Mapeo de sucursales a SucusarDTO
    public static SucusarDTO toDTO(Sucursar s){
        if (s == null) return null;
        return SucusarDTO.builder()
                .id(s.getId())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .build();
    }

    //Mapeo de ventas a VentaDTO
//    public static VentaDTO veDTO(VentaDTO v){
//       if (v == null) return null;
//      var detalle = v.getDetalleVenta().stream().map(  detalleVentaDTO ->
//              DetalleVentaDTO.builder()
//                      .id(detalleVentaDTO.getId())
//                      .nombreProducto(detalleVentaDTO.getNombreProducto())
//                      .cantidadProducto(detalleVentaDTO.getCantidadProducto())
//                      .precio(detalleVentaDTO.getPrecio())
//                      .subtotal(detalleVentaDTO.getSubtotal() * detalleVentaDTO.getCantidadProducto())
//                      .build()
//
//      ).collect(Collectors.toList());
//
//      var total = detalle.stream()
//              .map(DetalleVentaDTO::getSubtotal).
//              reduce(0.0, Double::sum);
//
//      return VentaDTO.builder()
//              .id(v.getId())
//              .fecha(v.getFecha())
//              .estado(v.getEstado())
//              .idSucursal(v.getIdSucursal())
//              .detalleVenta(detalle)
//              .total(total)
//              .build();
//    }
    public static VentaDTO veDTO(Venta v) {
        if (v == null) return null;
        var detalle = v.getDetalleVenta().stream().map(det ->
                DetalleVentaDTO.builder()
                        .id(det.getId())
                        .nombreProducto(det.getProducto().getNombre())
                        .cantidadProducto(det.getCantidadProducto())
                        .precio(det.getPrecioProducto())
                        .subtotal(det.getPrecioProducto() * det.getCantidadProducto())
                        .build()
        ).collect(Collectors.toList());

        var total = detalle.stream()
                .map(DetalleVentaDTO::getSubtotal)
                .reduce(0.0, Double::sum);

        return VentaDTO.builder()
                .id(v.getId())
                .fecha(v.getFecha())
                .estado(v.getEstado())
                .idSucursal(v.getSucursar().getId())
                .detalleVenta(detalle)
                .total(total)
                .build();
    }
}
