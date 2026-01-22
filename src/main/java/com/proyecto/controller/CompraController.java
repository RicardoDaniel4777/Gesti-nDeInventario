package com.proyecto.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.model.Compra;
import com.proyecto.repository.CompraRepository;
import com.proyecto.service.CompraService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class CompraController {

    private final CompraService compraService;
    private final CompraRepository compraRepository;

    @PostMapping("/clientes/{clienteId}/compras/confirmar")
    @ResponseStatus(HttpStatus.CREATED)
    public Compra confirmar(@PathVariable Long clienteId) {
        return compraService.confirmarCompra(clienteId);
    }

    @GetMapping("/compras")
    public List<Compra> listar() {
        return compraRepository.findAll();
    }

    @GetMapping("/compras/{id}")
    public Compra buscar(@PathVariable Long id) {
        return compraRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Compra no encontrada"));
    }
}
