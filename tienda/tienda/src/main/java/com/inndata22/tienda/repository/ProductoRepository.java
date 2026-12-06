package com.inndata22.tienda.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.inndata22.tienda.entity.ProductoEntity;

public interface ProductoRepository
    extends JpaRepository<ProductoEntity, Long>{
    
    @Query("select p from ProductoEntity p where p.precio > :precio")
        List<ProductoEntity> findByPrecioGreaterThan(
            @Param("precio") BigDecimal precio);

}