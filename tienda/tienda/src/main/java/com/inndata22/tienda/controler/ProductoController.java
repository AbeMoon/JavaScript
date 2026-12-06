package com.inndata22.tienda.controler;

import java.util.List;
import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.inndata22.tienda.dto.ProductoDto;
import com.inndata22.tienda.service.implementacion.ProductoService;

@RestController 
@RequestMapping ("/api/v1")
public class ProductoController {
    @Autowired
    ProductoService productoService;
    @GetMapping ("/productos")

    public List<ProductoDto> readAllProductos(){
        return productoService.readAllProductos();
    }

    @GetMapping ("/productos/precio-mayor")
    public List<ProductoDto> findByPrecioGreaterThan(
            @RequestParam BigDecimal precio){
        return productoService.findByPrecioGreaterThan(precio);
    }


}
