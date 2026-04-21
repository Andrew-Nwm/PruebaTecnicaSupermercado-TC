package com.quantyx.PruebaTecnicaSupermercado.service;

import com.quantyx.PruebaTecnicaSupermercado.dto.SucursalDTO;
import com.quantyx.PruebaTecnicaSupermercado.model.Sucursal;

import java.util.List;

public interface ISucursalService {

    List<SucursalDTO> traerSucursales();

    // Es bueno para no devolver json vacíos, es decir, se usa para ver la información cada que se cree un objeto mediante el DTO
    SucursalDTO crearSucursal(SucursalDTO sucursalDto);

    SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDto);

    void eliminarSucursal(Long id);

}
