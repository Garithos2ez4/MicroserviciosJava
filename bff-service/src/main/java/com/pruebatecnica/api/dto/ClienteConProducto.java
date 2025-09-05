package com.pruebatecnica.api.dto;

import java.util.List;

import lombok.Data;
@Data
public class ClienteConProducto {
    public ClienteDTO cliente;
    public List<ProductoDTO> productos;

}
