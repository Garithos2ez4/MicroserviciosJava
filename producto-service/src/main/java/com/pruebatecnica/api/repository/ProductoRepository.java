package com.pruebatecnica.api.repository;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.pruebatecnica.api.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long>{
	List<Producto> findByCodigoUnicoCliente(String codigoUnicoCliente);

}
