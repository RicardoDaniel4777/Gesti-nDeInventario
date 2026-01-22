package com.proyecto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.model.Administrador;

public interface AdministradorRepository extends JpaRepository<Administrador, Long> {
}
