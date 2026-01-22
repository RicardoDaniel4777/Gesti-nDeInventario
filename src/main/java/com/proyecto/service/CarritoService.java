package com.proyecto.service;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proyecto.model.Carrito;
import com.proyecto.model.Cliente;
import com.proyecto.model.ItemCarrito;
import com.proyecto.model.Producto;
import com.proyecto.repository.CarritoRepository;
import com.proyecto.repository.ClienteRepository;
import com.proyecto.repository.ItemCarritoRepository;
import com.proyecto.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CarritoService {

    private final CarritoRepository carritoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;
    private final ItemCarritoRepository itemCarritoRepository;

    @Transactional
    public Carrito agregarProducto(Long clienteId, Long productoId, int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        Carrito carrito = obtenerOCrearCarrito(clienteId);
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        Optional<ItemCarrito> existente = carrito.getItems().stream()
                .filter(i -> i.getProducto().getId().equals(productoId))
                .findFirst();

        ItemCarrito item = existente.orElseGet(() -> {
            ItemCarrito nuevo = ItemCarrito.builder()
                    .carrito(carrito)
                    .producto(producto)
                    .cantidad(0)
                    .subtotal(0)
                    .build();
            carrito.getItems().add(nuevo);
            return nuevo;
        });

        item.setCantidad(item.getCantidad() + cantidad);
        item.setSubtotal(item.getCantidad() * producto.getPrecioActual());

        return carritoRepository.save(carrito);
    }

    @Transactional
    public Carrito actualizarCantidad(Long clienteId, Long itemId, int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        Carrito carrito = obtenerOCrearCarrito(clienteId);
        ItemCarrito item = carrito.getItems().stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Item no encontrado en el carrito"));

        if (cantidad == 0) {
            carrito.getItems().remove(item);
            itemCarritoRepository.delete(item);
        } else {
            item.setCantidad(cantidad);
            item.setSubtotal(cantidad * item.getProducto().getPrecioActual());
        }
        return carritoRepository.save(carrito);
    }

    @Transactional
    public Carrito eliminarProducto(Long clienteId, Long itemId) {
        Carrito carrito = obtenerOCrearCarrito(clienteId);
        ItemCarrito item = carrito.getItems().stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Item no encontrado en el carrito"));
        carrito.getItems().remove(item);
        itemCarritoRepository.delete(item);
        return carritoRepository.save(carrito);
    }

    @Transactional(readOnly = true)
    public double calcularTotal(Long clienteId) {
        Carrito carrito = obtenerOCrearCarrito(clienteId);
        return carrito.getItems().stream()
                .mapToDouble(ItemCarrito::getSubtotal)
                .sum();
    }

    @Transactional(readOnly = true)
    public Carrito obtenerCarrito(Long clienteId) {
        return obtenerOCrearCarrito(clienteId);
    }

    @Transactional
    public Carrito vaciar(Long clienteId) {
        Carrito carrito = obtenerOCrearCarrito(clienteId);
        carrito.getItems().clear();
        return carritoRepository.save(carrito);
    }

    private Carrito obtenerOCrearCarrito(Long clienteId) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

        return carritoRepository.findByClienteId(clienteId)
                .orElseGet(() -> {
                    Carrito nuevo = Carrito.builder()
                            .cliente(cliente)
                            .build();
                    cliente.setCarrito(nuevo);
                    return carritoRepository.save(nuevo);
                });
    }
}
