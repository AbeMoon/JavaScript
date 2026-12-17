package com.inndata22.tienda.controler;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inndata22.tienda.entity.PedidoEntity;
import com.inndata22.tienda.service.implementacion.PedidoService;

@RestController 
@RequestMapping ("/api/v1")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping ("/pedidos")
    public List <PedidoEntity> readAll(){
        return pedidoService.readAll();
    }

}
