package com.inndata22.tienda.controler;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inndata22.tienda.entity.ClienteEntity;
import com.inndata22.tienda.service.implementacion.ClienteService;

@RestController 
@RequestMapping ("/api/v1")
public class ClienteController {

    ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping ("/clientes")
    public List<ClienteEntity> readAll(){
        return clienteService.readAll();
    }
    
}
