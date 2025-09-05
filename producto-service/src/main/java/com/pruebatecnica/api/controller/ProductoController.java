package com.pruebatecnica.api.controller;

import java.util.List;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pruebatecnica.api.dto.ProductoDTO;
import com.pruebatecnica.api.mapper.ProductoMapper;
import com.pruebatecnica.api.model.Producto;
import com.pruebatecnica.api.repository.ProductoRepository;
import com.pruebatecnica.api.service.ProductoService;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoRepository productoRepository;
    private final ProductoService service;
    private final ProductoMapper mapper;

    public ProductoController(ProductoRepository productoRepository,
                              ProductoService service,
                              ProductoMapper mapper) {
        this.productoRepository = productoRepository;
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping("/{codigoUnico}")
    public List<ProductoDTO> obtenerPorCodigo(@PathVariable("codigoUnico") String codigoUnico) {
        return productoRepository.findByCodigoUnicoCliente(codigoUnico)
                                 .stream()
                                 .map(mapper::toDto)
                                 .toList();
    }

    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }
}

