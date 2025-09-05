package com.pruebatecnica.api.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.pruebatecnica.api.dto.ClienteDTO;

@FeignClient(name = "cliente-service")
public interface ClienteFeignClient {
    @GetMapping("/api/clientes/{codigo}")
    ClienteDTO obtenerCliente(@PathVariable("codigo") String codigo);
}