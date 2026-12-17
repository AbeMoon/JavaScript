package com.inndata22.tienda.service.implementacion;

import java.util.List;

import org.springframework.stereotype.Service;

import com.inndata22.tienda.entity.PedidoEntity;
import com.inndata22.tienda.repository.PedidoRepository;
import com.inndata22.tienda.service.IPedidoService;

@Service 
public class PedidoService implements IPedidoService {

    PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public List<PedidoEntity> readAll() {
        return pedidoRepository.findAll();
    }

    

}
