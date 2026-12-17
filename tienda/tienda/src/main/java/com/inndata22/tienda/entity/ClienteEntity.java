package com.inndata22.tienda.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor 
@NoArgsConstructor 
@Data 

@Entity 
@Table (name="cliente")
public class ClienteEntity {
    
    @Id 
    @Column (name = "cliente_id")
    private Integer clienteId;

    @Column (name = "nombre")
    private String nombre;

    @Column (name = "ape_pat")
    private String apePat;

    @JoinColumn (name = "id_direccion")
    @ManyToOne (cascade = CascadeType.ALL)
    private DireccionEntity direccion;

    @Column (name = "telefono")
    private String telefono;
}
