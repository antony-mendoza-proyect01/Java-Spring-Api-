package com.example.demos.service;

import com.example.demos.dto.DetalleVentaDTO;
import com.example.demos.dto.VentaDTO;
import com.example.demos.exception.NotFoundException;
import com.example.demos.mapper.Mapper;
import com.example.demos.model.DetalleVenta;
import com.example.demos.model.Producto;
import com.example.demos.model.Sucursar;
import com.example.demos.model.Venta;
import com.example.demos.repository.ProductoRepository;
import com.example.demos.repository.SucursalRepository;
import com.example.demos.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service

public class VentaService  implements IVentaService{

    @Autowired
    private VentaRepository _ventaRepository;
    @Autowired
    private ProductoRepository _productoRepository;
    @Autowired
    private SucursalRepository _sucursalRepository;

    @Override
    public List<VentaDTO> obtenerVenta() {

        List<Venta> ventas = _ventaRepository.findAll();
        List<VentaDTO> ventasDto = new ArrayList<>();
        VentaDTO dto;

        for (Venta v : ventas) {
            dto = Mapper.veDTO(v);
            ventasDto.add(dto);
        }
        return ventasDto;
    }

    @Override
    public  VentaDTO crearVenta(VentaDTO ventaDto) {
            //Validaciones de una venta
        if (ventaDto == null) throw new NotFoundException("Venta no puede ser nula");
        if (ventaDto.getIdSucursal() == null) throw new NotFoundException("Sucursal no encontrado");
        if (ventaDto.getDetalleVenta() == null || ventaDto.getDetalleVenta().isEmpty())
            throw new NotFoundException("Debe incluir al menos un producto");

        //Buscar sucursdal
        Sucursar sucursar = _sucursalRepository.findById(ventaDto.getIdSucursal()).orElse(null);
        if (sucursar == null){
            throw new NotFoundException("Sucursal no encontrada");
        }
        //Crear venta
        Venta venta = new Venta();
        venta.setFecha(ventaDto.getFecha());
        venta.setSucursar(sucursar);
        venta.setEstado(ventaDto.getEstado());
        venta.setTotal(ventaDto.getTotal());

        //Lista de detalles
        // --Z aca estan los productos
        List<DetalleVenta> detalles = new ArrayList<>();
        //total
        Double totalCalculado = 0.0;

        for (DetalleVentaDTO det : ventaDto.getDetalleVenta()) {
            // buscar producto por id (tu detDto usa id como id producto
            Producto producto = _productoRepository.findByNombre(det.getNombreProducto()).orElse(null);
            if (producto == null) {
                throw new NotFoundException("Producto no encontrado" + det.getNombreProducto());
            }
            DetalleVenta detalle = new DetalleVenta();
            detalle.setCantidadProducto(det.getCantidadProducto());
            detalle.setPrecioProducto(producto.getPrecio());
            detalle.setProducto(producto);
            detalle.setVenta(venta);
            detalles.add(detalle);
            //Total
            totalCalculado = totalCalculado + (det.getPrecio()* det.getCantidadProducto());
        }
        //seteamos la lista de detalles de venta
        venta.setDetalleVenta(detalles);

        //Guardamos la venta en BD
        venta = _ventaRepository.save(venta);

        //Mapeo de salida
        VentaDTO ventaSalida = Mapper.veDTO(venta);

        return ventaSalida;
    }

    @Override
    public VentaDTO actualizarVenta(long id, VentaDTO ventaDto) {
        //Buscar si la venta existe para actualizarla
        Venta venta = _ventaRepository.findById(id).orElse(null);
        if (venta == null) throw new NotFoundException("Venta no encontrada");

        if (ventaDto.getFecha()!=null){
            venta.setFecha(ventaDto.getFecha());
        }
        if (ventaDto.getEstado()!=null){
            venta.setEstado(ventaDto.getEstado());
        }
        if (ventaDto.getTotal()!=null){
            venta.setTotal(ventaDto.getTotal());
        }
        if (ventaDto.getIdSucursal() !=null){
            Sucursar sucursar = (_sucursalRepository.findById(ventaDto.getIdSucursal()).orElse(null));
            if (sucursar != null) throw new NotFoundException("Sucursal no encontrada");
            venta.setSucursar(sucursar);
        }
        _ventaRepository.save(venta);

        VentaDTO ventaSalida = Mapper.veDTO(venta);

        return ventaSalida;
    }

    @Override
    public void eliminarVenta(long id) {
        Venta venta = _ventaRepository.findById(id).orElse(null);
        if (venta == null) throw new NotFoundException("Venta no encontrada");
        _ventaRepository.delete(venta);
    }
}
