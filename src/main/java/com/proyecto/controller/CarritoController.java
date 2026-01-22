package com.proyecto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.model.Carrito;
import com.proyecto.service.CarritoService;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/clientes/{clienteId}/carrito")
@RequiredArgsConstructor
public class CarritoController {

    private final CarritoService carritoService;

    @GetMapping
    public Carrito obtener(@PathVariable Long clienteId) {
        return carritoService.obtenerCarrito(clienteId);
    }

    @PostMapping("/items")
    @ResponseStatus(HttpStatus.CREATED)
    public Carrito agregar(@PathVariable Long clienteId, @RequestBody ItemRequest request) {
        return carritoService.agregarProducto(clienteId, request.getProductoId(), request.getCantidad());
    }

    @PutMapping("/items/{itemId}")
    public Carrito actualizar(@PathVariable Long clienteId, @PathVariable Long itemId, @RequestBody ItemRequest request) {
        return carritoService.actualizarCantidad(clienteId, itemId, request.getCantidad());
    }

    @DeleteMapping("/items/{itemId}")
    public Carrito eliminar(@PathVariable Long clienteId, @PathVariable Long itemId) {
        return carritoService.eliminarProducto(clienteId, itemId);
    }

    @DeleteMapping
    public Carrito vaciar(@PathVariable Long clienteId) {
        return carritoService.vaciar(clienteId);
    }

    @GetMapping("/total")
    public double total(@PathVariable Long clienteId) {
        return carritoService.calcularTotal(clienteId);
    }

    @Data
    public static class ItemRequest {
        private Long productoId;
        private int cantidad;
    }
}
