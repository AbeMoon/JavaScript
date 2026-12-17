package com.inndata22.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inndata22.tienda.entity.ClienteEntity;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Integer> {

}
