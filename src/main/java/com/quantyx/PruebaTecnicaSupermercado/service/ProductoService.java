package com.quantyx.PruebaTecnicaSupermercado.service;

import com.quantyx.PruebaTecnicaSupermercado.dto.ProductoDTO;
import com.quantyx.PruebaTecnicaSupermercado.exception.NotFoundException;
import com.quantyx.PruebaTecnicaSupermercado.mapper.Mapper;
import com.quantyx.PruebaTecnicaSupermercado.model.Producto;
import com.quantyx.PruebaTecnicaSupermercado.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService implements IProductoService {

    @Autowired
    private ProductoRepository repo;

    @Override
    public List<ProductoDTO> traerProductos() {
        return repo.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO ProductoDTO) {
        var prod = Producto.builder()
                .nombre(ProductoDTO.getNombre())
                .categoria(ProductoDTO.getCategoria())
                .precio(ProductoDTO.getPrecio())
                .cantidad(ProductoDTO.getCantidad())
                .build();
        return Mapper.toDTO(repo.save(prod));
    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO) {
        //Buscar si existe
        Producto producto = repo.findById(id).orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        producto.setNombre(productoDTO.getNombre());
        producto.setCategoria(productoDTO.getCategoria());
        producto.setCantidad(productoDTO.getCantidad());
        producto.setPrecio(productoDTO.getPrecio());

        return Mapper.toDTO(repo.save(producto));

    }

    @Override
    public void borrarProducto(Long id) {
        if (!repo.existsById(id)) {
            throw  new NotFoundException("Producto no encontrado para eliminación");
        }
        repo.deleteById(id);
    }
}
