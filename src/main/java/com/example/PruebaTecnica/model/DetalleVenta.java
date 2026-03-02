package com.example.PruebaTecnica.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetalleVenta {

    //Id del detalle
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Venta realizada
    @ManyToOne
    private Venta venta;

    //Prodcuto
    @ManyToOne
    private Producto prod;
    private Integer cantProd;
    private Double precio;

}
