package com.inndata22.tienda.service.implementacion;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inndata22.tienda.dto.ProductoDto;
import com.inndata22.tienda.repository.ProductoRepository;
import com.inndata22.tienda.service.IProductoService;

@Service 
public class ProductoService implements  IProductoService{

    //Inyeccion de dependencias
    @Autowired 
    ProductoRepository productoRepository;

    @Override
    public List<ProductoDto> readAllProductos() {
        return productoRepository.findAll().stream().map(
            p -> new ProductoDto(p.getId(),p.getNombre(),p.getTipoProducto())
        ).toList();
    }



}