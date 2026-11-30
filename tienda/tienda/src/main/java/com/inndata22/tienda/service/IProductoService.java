package com.inndata22.tienda.service;

import java.util.List;

import com.inndata22.tienda.dto.ProductoDto;

public interface IProductoService {

    // metodos read
    public List<ProductoDto> readAllProductos();

}
