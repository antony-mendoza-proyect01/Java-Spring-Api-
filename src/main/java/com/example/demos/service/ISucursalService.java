package com.example.demos.service;


import com.example.demos.dto.SucusarDTO;

import java.util.List;

public interface ISucursalService {

    List<SucusarDTO>traerSucursales();
    SucusarDTO crearSucursal(SucusarDTO sucursalDto);
    SucusarDTO actualizarSucursal(long id,SucusarDTO sucursalDto);
    void eliminarSucursal(long id);

}
