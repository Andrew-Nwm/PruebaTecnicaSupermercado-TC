package com.quantyx.PruebaTecnicaSupermercado.mapper;

import com.quantyx.PruebaTecnicaSupermercado.dto.DetalleVentaDTO;
import com.quantyx.PruebaTecnicaSupermercado.dto.ProductoDTO;
import com.quantyx.PruebaTecnicaSupermercado.dto.SucursalDTO;
import com.quantyx.PruebaTecnicaSupermercado.dto.VentaDTO;
import com.quantyx.PruebaTecnicaSupermercado.model.Producto;
import com.quantyx.PruebaTecnicaSupermercado.model.Sucursal;
import com.quantyx.PruebaTecnicaSupermercado.model.Venta;

import java.util.stream.Collectors;

public class Mapper {

    //Mapeo de Producto a ProductoDTO
    public static ProductoDTO toDTO(Producto producto) {
        if (producto == null) return null;

        return ProductoDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .categoria(producto.getCategoria())
                .precio(producto.getPrecio())
                .cantidad(producto.getCantidad())
                .build();
    }

    //Mapeo de Venta a VentaDTO
    public static VentaDTO toDTO(Venta venta) {
        if (venta == null) return null;

        var detalle =  venta.getDetalle().stream().map(det ->
                DetalleVentaDTO.builder()
                        .id(det.getProducto().getId())
                        .nombreProd(det.getProducto().getNombre())
                        .cantProd(det.getCantProd())
                        .precio(det.getPrecioUnitario())
                        .subtotal(det.getPrecioUnitario() * det.getCantProd())
                        .build()
        ).collect(Collectors.toList());

        var total = detalle.stream().map(DetalleVentaDTO::getSubtotal).reduce(0.0, Double::sum);

        return VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .idSucursal(venta.getSucursal().getId())
                .estado(venta.getEstado())
                .detalle(detalle)
                .total(total)
                .build();
    }

    //Mapeo de Sucursal a SucursalDTO

    public static SucursalDTO toDTO(Sucursal sucursal) {
        if (sucursal == null) return null;

        return SucursalDTO.builder()
                .id(sucursal.getId())
                .nombre(sucursal.getNombre())
                .direccion(sucursal.getDireccion())
                .build();
    }

}

