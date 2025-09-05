package com.pruebatecnica.api.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pruebatecnica.api.model.Cliente;
import com.pruebatecnica.api.repository.ClienteRepository;
import com.pruebatecnica.api.util.Base64Util;



@Service
public class ClienteService {
	  @Autowired
	    private ClienteRepository clienteRepository;

	    public Cliente guardarCliente(Cliente cliente) {
	        // Encriptamos el código único
	        String codigoEncriptado = Base64Util.encrypt(cliente.getCodigoUnico());
	        cliente.setCodigoUnico(codigoEncriptado);
	        return clienteRepository.save(cliente);
	    }

	    public Optional<Cliente> obtenerCodigo(String codigoOriginal) {
	        // Encriptamos el código recibido para buscarlo
	        String codigoEncriptado = Base64Util.encrypt(codigoOriginal);
	        return clienteRepository.findById(codigoEncriptado);
	    }
	}