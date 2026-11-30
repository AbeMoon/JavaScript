package com.inndata22.tienda.dto;

public class ProductoDto {
    
    private Long Id;
    private String nombre;
    private String tipo_producto;
    
    public ProductoDto(Long id, String nombre, String tipo_producto) {
        Id = id;
        this.nombre = nombre;
        this.tipo_producto = tipo_producto;
    }

    public ProductoDto() {
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo_producto() {
        return tipo_producto;
    }

    public void setTipo_producto(String tipo_producto) {
        this.tipo_producto = tipo_producto;
    }

}
