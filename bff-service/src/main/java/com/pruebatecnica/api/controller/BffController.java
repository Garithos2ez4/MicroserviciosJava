package com.pruebatecnica.api.controller;

import com.pruebatecnica.api.dto.ClienteConProducto;
import com.pruebatecnica.api.service.BffService;

import jakarta.annotation.PostConstruct;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bff")
public class BffController {

    private final BffService bffService;

    public BffController(BffService bffService) {
        this.bffService = bffService;
    }
    @PostConstruct
    public void init() {
        System.out.println(">>> BffController cargado correctamente");
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<ClienteConProducto> obtenerTodo(
            @PathVariable("codigo") String codigo,
            @RequestHeader(name = "tracking-id", required = false) String trackingId) {

        System.out.println(">>> Ingresando al endpoint BFF");
        System.out.println("Tracking-ID: " + trackingId);
        System.out.println("Código encriptado recibido: " + codigo);

        try {
            ClienteConProducto datos = bffService.obtenerTodo(codigo, trackingId);

            if (datos == null) {
                System.out.println(">>> El objeto ClienteConProducto es NULL");
                return ResponseEntity.noContent().build();
            }

            System.out.println("Cliente recibido: " + datos.cliente);
            System.out.println("Productos recibidos: " + datos.productos);

            return ResponseEntity.ok(datos);
        } catch (Exception e) {
            e.printStackTrace(); 
            return ResponseEntity.internalServerError().build();
        }
    }

}
