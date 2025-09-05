package com.pruebatecnica.api.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.pruebatecnica.api.dto.ProductoDTO;

@FeignClient(name = "producto-service")
public interface ProductoFeignClient {
    @GetMapping("/api/productos/{codigo}")
    List<ProductoDTO> obtenerProductos(@PathVariable("codigo") String codigo);
}