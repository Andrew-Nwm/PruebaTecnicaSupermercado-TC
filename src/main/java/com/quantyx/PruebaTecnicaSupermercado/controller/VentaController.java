package com.quantyx.PruebaTecnicaSupermercado.controller;

import com.quantyx.PruebaTecnicaSupermercado.dto.VentaDTO;
import com.quantyx.PruebaTecnicaSupermercado.service.IVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private IVentaService ventaService;

    @GetMapping
    public ResponseEntity<List<VentaDTO>> obtenerVentas(){
        return ResponseEntity.ok(ventaService.traerVentas());
    }

    /*
     * Crear una venta usando directamente VentaDTO en la request
     * Opción simple: Sin request separado (Se espera que el DTO traiga la información)
     */

    @PostMapping
    public ResponseEntity<VentaDTO> crearVenta(@RequestBody VentaDTO ventaDTO){
        VentaDTO ventaCreada = ventaService.crearVenta(ventaDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(ventaCreada.getId())
                .toUri();

        return ResponseEntity.created(location).body(ventaCreada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VentaDTO> actualizarVenta(@PathVariable Long id, @RequestBody VentaDTO ventaDTO){
        return ResponseEntity.ok(ventaService.actualizarVenta(id, ventaDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<VentaDTO> eliminarVenta(@PathVariable Long id){
        ventaService.eliminarVenta(id);
        return ResponseEntity.noContent().build();
    }

}
