package com.pruebatecnica.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pruebatecnica.api.model.Cliente;



public interface ClienteRepository extends JpaRepository<Cliente, String> {
	
}
