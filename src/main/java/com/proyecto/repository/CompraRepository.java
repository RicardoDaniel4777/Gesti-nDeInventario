package com.proyecto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.model.Compra;

public interface CompraRepository extends JpaRepository<Compra, Long> {
}
