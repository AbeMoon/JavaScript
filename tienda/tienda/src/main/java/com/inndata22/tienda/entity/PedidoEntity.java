package com.inndata22.tienda.entity;

import java.time.LocalDate;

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

@NoArgsConstructor 
@AllArgsConstructor 
@Data

@Entity 
@Table(name="pedido")
public class PedidoEntity {

    @Id
    @Column (name = "numero_pedido")
    private Integer numerpoPedido;

    @JoinColumn(name = "numCli")
    private ClienteEntity cliente;

    @Column (name = "fecha_envio")
    private LocalDate fechaEnvio;

    @JoinColumn (name = "producto_id")
    @ManyToOne (cascade = CascadeType.ALL)
    private ProductoEntity producto;

    @Column (name = "cantidad")
    private Integer cantidad;

}