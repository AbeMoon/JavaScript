package com.inndata22.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inndata22.tienda.entity.ProductoEntity;

public interface ProductoRepository extends JpaRepository<ProductoEntity, Long>{
    
    

}