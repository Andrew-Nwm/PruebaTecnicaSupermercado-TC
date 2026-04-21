package com.quantyx.PruebaTecnicaSupermercado.dto;


import lombok.*;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class VentaDTO {
    //Datos venta
    private Long id;
    private LocalDate fecha;
    private String estado;
    private Double total;

    //Datos sucursal
    private Long idSucursal;

    //Lista de detalles
    private List<DetalleVentaDTO> detalle;
}
