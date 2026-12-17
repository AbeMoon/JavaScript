package com.inndata22.tienda.service.implementacion;

import java.util.List;

import org.springframework.stereotype.Service;

import com.inndata22.tienda.entity.ClienteEntity;
import com.inndata22.tienda.repository.ClienteRepository;
import com.inndata22.tienda.service.IClienteService;

@Service 
public class ClienteService implements IClienteService{

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<ClienteEntity> readAll() {
        return clienteRepository.findAll();
    }

}
