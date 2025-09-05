package com.pruebatecnica.api.mapper;

import com.pruebatecnica.api.dto.ProductoDTO;
import com.pruebatecnica.api.model.Producto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductoMapper {
    ProductoDTO toDto(Producto producto);
    Producto toEntity(ProductoDTO productoDto);
}