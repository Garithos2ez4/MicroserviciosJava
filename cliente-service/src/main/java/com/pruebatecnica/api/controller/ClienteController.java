package com.pruebatecnica.api.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.pruebatecnica.api.mapper.ClienteMapper;
import com.pruebatecnica.api.model.Cliente;
import com.pruebatecnica.api.repository.*;
import com.pruebatecnica.api.service.ClienteService;



@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository clienteRepository;
    private final ClienteService servicio;
    private final ClienteMapper mapper;


    public ClienteController(ClienteRepository clienteRepository,
                             ClienteService servicio,
                             ClienteMapper mapper) {
        this.clienteRepository = clienteRepository;
        this.servicio = servicio;
        this.mapper = mapper;
    }


    //aqui se debe especificar codigo porque si no spring no sabe que traer y arroja errores :v
    @GetMapping("/{codigo}")
    public ResponseEntity<Cliente> traerCliente(@PathVariable("codigo") String codigo) {
        return clienteRepository.findById(codigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        return servicio.guardarCliente(cliente);
    }

 
}

