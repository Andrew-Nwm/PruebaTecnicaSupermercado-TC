package com.quantyx.PruebaTecnicaSupermercado.service;

import com.quantyx.PruebaTecnicaSupermercado.dto.SucursalDTO;
import com.quantyx.PruebaTecnicaSupermercado.exception.NotFoundException;
import com.quantyx.PruebaTecnicaSupermercado.mapper.Mapper;
import com.quantyx.PruebaTecnicaSupermercado.model.Producto;
import com.quantyx.PruebaTecnicaSupermercado.model.Sucursal;
import com.quantyx.PruebaTecnicaSupermercado.repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SucursalService implements ISucursalService{

    @Autowired
    private SucursalRepository repo;

    @Override
    public List<SucursalDTO> traerSucursales() {
        return repo.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    @Override
    public SucursalDTO crearSucursal(SucursalDTO sucursalDto) {
        Sucursal sucursal = Sucursal.builder()
                .nombre(sucursalDto.getNombre())
                .direccion(sucursalDto.getDireccion())
                .build();

        return Mapper.toDTO(repo.save(sucursal));

    }

    @Override
    public SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDto) {
        Sucursal sucursal = repo.findById(id).orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));
        sucursal.setNombre(sucursalDto.getNombre());
        sucursal.setDireccion(sucursalDto.getDireccion());

        return Mapper.toDTO(repo.save(sucursal));

    }

    @Override
    public void eliminarSucursal(Long id) {
        if (!repo.existsById(id)) {
            throw  new NotFoundException("Sucursal no encontrada para eliminación");
        }
        repo.deleteById(id);

    }
}
