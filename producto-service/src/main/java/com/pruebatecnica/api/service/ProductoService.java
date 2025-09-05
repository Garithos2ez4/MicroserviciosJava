package com.pruebatecnica.api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pruebatecnica.api.model.Producto;
import com.pruebatecnica.api.repository.ProductoRepository;

@Service
public class ProductoService {
	@Autowired
	private ProductoRepository repo;
	
	public List<Producto> obtenerPorCliente(String codigoUnico){
		return repo.findByCodigoUnicoCliente(codigoUnico);
	}
	

}
