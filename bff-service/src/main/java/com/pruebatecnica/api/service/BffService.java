package com.pruebatecnica.api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.pruebatecnica.api.dto.ClienteConProducto;
import com.pruebatecnica.api.dto.ClienteDTO;
import com.pruebatecnica.api.dto.ProductoDTO;
import com.pruebatecnica.api.util.EncryptionUtil;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod; 



@Service
public class BffService {

    @Value("${cliente.service.url}")
    private String clienteUrl;

    @Value("${producto.service.url}")
    private String productoUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public ClienteConProducto obtenerTodo(String codigoEncriptado, String trackingId) {
     

        HttpHeaders headers = new HttpHeaders();
        headers.set("tracking-id", trackingId);
        HttpEntity<?> entity = new HttpEntity<>(headers);

        // Cliente
        ResponseEntity<ClienteDTO> clienteResponse = restTemplate.exchange(
            clienteUrl + "/" + codigoEncriptado, 
            HttpMethod.GET,
            entity,
            ClienteDTO.class
        );

        // Productos
        ResponseEntity<List<ProductoDTO>> productosResponse = restTemplate.exchange(
            productoUrl + "/" + codigoEncriptado,  
            HttpMethod.GET,
            entity,
            new ParameterizedTypeReference<List<ProductoDTO>>() {}
        );

        ClienteConProducto dto = new ClienteConProducto();
        dto.cliente = clienteResponse.getBody();
        dto.productos = productosResponse.getBody();
        System.out.println("Cliente: " + dto.cliente);
        System.out.println("Productos: " + dto.productos);

        return dto;
    }

}