package com.proyecto.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.model.Carrito;

public interface CarritoRepository extends JpaRepository<Carrito, Long> {

	Optional<Carrito> findByClienteId(Long clienteId);
}
