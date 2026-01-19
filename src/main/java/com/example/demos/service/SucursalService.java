package com.example.demos.service;

import com.example.demos.dto.SucusarDTO;
import com.example.demos.exception.NotFoundException;
import com.example.demos.mapper.Mapper;
import com.example.demos.model.Sucursar;
import com.example.demos.repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class SucursalService implements ISucursalService {

    @Autowired
    private SucursalRepository _sucursalRepository;

    @Override
    public List<SucusarDTO> traerSucursales() {
        return _sucursalRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();

    }

    @Override
    public SucusarDTO crearSucursal(SucusarDTO sucursalDto) {
        Sucursar sucursar = Sucursar.builder()
                .nombre(sucursalDto.getNombre())
                .direccion(sucursalDto.getDireccion())
                .build();
        return Mapper.toDTO(_sucursalRepository.save(sucursar));
    }

    @Override
    public SucusarDTO actualizarSucursal(long id, SucusarDTO sucursalDto) {
       Sucursar sucursar = _sucursalRepository.findById(id)
               .orElseThrow(() -> new NotFoundException("No se encontro la sucursal"));
       sucursar.setNombre(sucursalDto.getNombre());
       sucursar.setDireccion(sucursalDto.getDireccion());

       return Mapper.toDTO(_sucursalRepository.save(sucursar));
    }

    @Override
    public void eliminarSucursal(long id) {
        if(!_sucursalRepository.existsById(id)){
            throw new NotFoundException("No se encontro la sucursal para eliminar");
        }
        _sucursalRepository.deleteById(id);
    }
}
