package com.quantyx.PruebaTecnicaSupermercado.service;

import com.quantyx.PruebaTecnicaSupermercado.dto.DetalleVentaDTO;
import com.quantyx.PruebaTecnicaSupermercado.dto.VentaDTO;
import com.quantyx.PruebaTecnicaSupermercado.exception.NotFoundException;
import com.quantyx.PruebaTecnicaSupermercado.mapper.Mapper;
import com.quantyx.PruebaTecnicaSupermercado.model.DetalleVenta;
import com.quantyx.PruebaTecnicaSupermercado.model.Producto;
import com.quantyx.PruebaTecnicaSupermercado.model.Sucursal;
import com.quantyx.PruebaTecnicaSupermercado.model.Venta;
import com.quantyx.PruebaTecnicaSupermercado.repository.ProductoRepository;
import com.quantyx.PruebaTecnicaSupermercado.repository.SucursalRepository;
import com.quantyx.PruebaTecnicaSupermercado.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService implements IVentaService {

    @Autowired
    private VentaRepository ventaRepo;
    @Autowired
    private ProductoRepository productoRepo;
    @Autowired
    private SucursalRepository sucursalRepo;

    @Override
    public List<VentaDTO> traerVentas() {
        List<Venta> ventas = ventaRepo.findAll();
        List<VentaDTO> ventasDTO = new ArrayList<>();
        VentaDTO dto;
        for (Venta venta : ventas) {
            dto = Mapper.toDTO(venta);
            ventasDTO.add(dto);
        }

        return ventasDTO;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventaDTO) {
        // Validaciones
        if (ventaDTO == null) throw new RuntimeException("VentaDto es null");
        if (ventaDTO.getIdSucursal() == null) throw new RuntimeException("Debe indicar la sucursal");
        if (ventaDTO.getDetalle() == null || ventaDTO.getDetalle().isEmpty())
            throw new RuntimeException("Debe incluir por lo menos un detalle");

        // Buscar sucursal
        Sucursal sucursal = sucursalRepo.findById(ventaDTO.getIdSucursal()).orElse(null);
        if (sucursal == null) throw new NotFoundException("Sucursal no encontrado");

        //Crear venta
        Venta venta = new Venta();
        venta.setFecha(ventaDTO.getFecha());
        venta.setEstado(ventaDTO.getEstado());
        venta.setSucursal(sucursal);
        venta.setTotal(ventaDTO.getTotal());

        // Lista de detalles
        List<DetalleVenta> detalles = new ArrayList<>();
        Double totalCalculado = 0.0;
        for (DetalleVentaDTO detalleVentaDTO : ventaDTO.getDetalle()) {
            Producto producto = productoRepo.findByNombre(detalleVentaDTO.getNombreProd()).orElse(null);

            if (producto == null)
                throw new NotFoundException("Producto no encontrado: " + detalleVentaDTO.getNombreProd());

            // Crear el detalle de venta
            DetalleVenta detalleVenta = new DetalleVenta();
            detalleVenta.setProducto(producto);
            detalleVenta.setPrecioUnitario(detalleVentaDTO.getPrecio());
            detalleVenta.setCantProd(detalleVentaDTO.getCantProd());
            detalleVenta.setVenta(venta);

            detalles.add(detalleVenta);
            totalCalculado =  totalCalculado+(detalleVentaDTO.getPrecio()*detalleVentaDTO.getCantProd());
        }

        // Seteo de la lista detalle venta
        venta.setDetalle(detalles);

        // Guardar lista
        venta = ventaRepo.save(venta);

        // Mapeo de salida (forma verbosa)
         VentaDTO ventaSalida = Mapper.toDTO(venta);
         return ventaSalida;

    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDTO) {
        Venta venta = ventaRepo.findById(id).orElse(null);
        if (venta == null) throw new NotFoundException("Venta no encontrado");

        if (ventaDTO.getFecha() != null) venta.setFecha(ventaDTO.getFecha());
        if (ventaDTO.getEstado() != null) venta.setEstado(ventaDTO.getEstado());
        if (ventaDTO.getTotal() != null) venta.setTotal(ventaDTO.getTotal());
        if (ventaDTO.getIdSucursal() != null) {
            Sucursal sucursal = sucursalRepo.findById(ventaDTO.getIdSucursal()).orElse(null);
            if (sucursal == null) throw new NotFoundException("Sucursal no encontrado");
            venta.setSucursal(sucursal);
        }

        ventaRepo.save(venta);

        return Mapper.toDTO(venta);
    }

    @Override
    public void eliminarVenta(Long id) {
        Venta venta = ventaRepo.findById(id).orElse(null);
        if (venta == null) throw new NotFoundException("Venta no encontrado");
        ventaRepo.delete(venta);
    }
}
