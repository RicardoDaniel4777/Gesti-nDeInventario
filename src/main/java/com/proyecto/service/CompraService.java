package com.proyecto.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proyecto.model.Carrito;
import com.proyecto.model.Cliente;
import com.proyecto.model.Compra;
import com.proyecto.model.DetalleCompra;
import com.proyecto.model.ItemCarrito;
import com.proyecto.model.MovimientoStock;
import com.proyecto.model.Producto;
import com.proyecto.repository.CarritoRepository;
import com.proyecto.repository.ClienteRepository;
import com.proyecto.repository.CompraRepository;
import com.proyecto.repository.DetalleCompraRepository;
import com.proyecto.repository.MovimientoStockRepository;
import com.proyecto.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompraService {

    private final CompraRepository compraRepository;
    private final CarritoRepository carritoRepository;
    private final ProductoRepository productoRepository;
    private final MovimientoStockRepository movimientoStockRepository;
    private final DetalleCompraRepository detalleCompraRepository;
    private final ClienteRepository clienteRepository;

    @Transactional
    public Compra confirmarCompra(Long clienteId) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

        Carrito carrito = carritoRepository.findByClienteId(clienteId)
                .orElseThrow(() -> new IllegalStateException("El cliente no tiene carrito"));

        if (carrito.getItems().isEmpty()) {
            throw new IllegalStateException("El carrito esta vacio");
        }

        Compra compra = Compra.builder()
                .cliente(cliente)
                .fecha(LocalDateTime.now())
                .estado("CONFIRMADA")
                .detalles(new ArrayList<>())
                .build();

        double total = 0;
        for (ItemCarrito item : carrito.getItems()) {
            Producto producto = productoRepository.findById(item.getProducto().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

            if (producto.getStock() < item.getCantidad()) {
                throw new IllegalStateException("Stock insuficiente para el producto: " + producto.getNombre());
            }
            producto.setStock(producto.getStock() - item.getCantidad());
            productoRepository.save(producto);

            double precioHistorico = producto.getPrecioActual();
            double subtotal = precioHistorico * item.getCantidad();

            DetalleCompra detalle = DetalleCompra.builder()
                    .cantidad(item.getCantidad())
                    .precioHistorico(precioHistorico)
                    .subtotal(subtotal)
                    .producto(producto)
                    .compra(compra)
                    .build();
            compra.getDetalles().add(detalle);
            total += subtotal;

            MovimientoStock movimiento = MovimientoStock.builder()
                    .tipo("SALIDA")
                    .cantidad(item.getCantidad())
                    .fecha(LocalDateTime.now())
                    .motivo("Venta compra")
                    .producto(producto)
                    .build();
            movimientoStockRepository.save(movimiento);
        }

        compra.setTotal(total);
        Compra guardada = compraRepository.save(compra);
        detalleCompraRepository.saveAll(guardada.getDetalles());

        carrito.getItems().clear();
        carritoRepository.save(carrito);

        return guardada;
    }
}
