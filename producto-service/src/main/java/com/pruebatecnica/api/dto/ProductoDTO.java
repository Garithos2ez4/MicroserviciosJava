package com.pruebatecnica.api.dto;

import lombok.Data;


@Data
public class ProductoDTO {
    private Long id;
    private String codigoUnicoCliente;
    private String tipo;
    private String nombre;
    private double saldo;
}
