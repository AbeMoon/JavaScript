package com.inndata22.tienda.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="direccion")
public class DireccionEntity {

    @Id
    @Column (name = "id_direccion")
    private Integer idDireccion;

    @Column (name = "calle")
    private String calle;

    @Column (name = "ciudad")
    private String ciudad;

    @Column (name = "cp", length = 5)
    private String cp;

    @Column (name = "estado")
    private String estado;

}
