package com.quantyx.PruebaTecnicaSupermercado.service;

import com.quantyx.PruebaTecnicaSupermercado.dto.ProductoDTO;

import java.util.List;

public interface IProductoService {

    List<ProductoDTO> traerProductos();

    ProductoDTO crearProducto(ProductoDTO ProductoDTO);

    ProductoDTO actualizarProducto(Long id, ProductoDTO ProductoDTO);

    void borrarProducto(Long id);

}
