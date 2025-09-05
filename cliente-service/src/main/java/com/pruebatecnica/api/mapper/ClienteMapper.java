package com.pruebatecnica.api.mapper;

import org.mapstruct.Mapper;

import com.pruebatecnica.api.dto.ClienteDTO;
import com.pruebatecnica.api.model.Cliente;



@Mapper(componentModel = "spring")
public interface ClienteMapper {
	ClienteDTO toDto(Cliente cliente);

}
