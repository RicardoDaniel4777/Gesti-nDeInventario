package com.proyecto.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.model.MovimientoStock;
import com.proyecto.repository.MovimientoStockRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/movimientos-stock")
@RequiredArgsConstructor
public class MovimientoStockController {

    private final MovimientoStockRepository movimientoStockRepository;

    @GetMapping
    public List<MovimientoStock> listar() {
        return movimientoStockRepository.findAll();
    }
}
