package com.ecommerce.catalogo.domain.usecase;

import com.ecommerce.catalogo.domain.exception.CantidadNegativaException;
import com.ecommerce.catalogo.domain.exception.CantidadNulaException;
import com.ecommerce.catalogo.domain.model.Carrito;
import com.ecommerce.catalogo.domain.model.ItemCarrito;

import java.util.Optional;

public class ItemCarritoUseCase {


    public Carrito agregarOActualizarItem(Carrito carrito, ItemCarrito nuevoItem) {
        Optional<ItemCarrito> existente = carrito.getItems().stream()
                .filter(item -> item.getProductoId().equals(nuevoItem.getProductoId()))
                .findFirst();

        if (existente.isPresent()) {
            ItemCarrito item = existente.get();
            item.setCantidad(item.getCantidad() + nuevoItem.getCantidad());
            item.setSubtotal(item.getCantidad() * item.getPrecioUnitario());
        } else {
            nuevoItem.setSubtotal(nuevoItem.getCantidad() * nuevoItem.getPrecioUnitario());
            carrito.getItems().add(nuevoItem);
        }

        double total = carrito.getItems().stream()
                .mapToDouble(ItemCarrito::getSubtotal)
                .sum();
        carrito.setPrecioTotal(total);

        return carrito;
    }

    public Carrito eliminarItem(Carrito carrito, Long productoId) {
        carrito.getItems().removeIf(item -> item.getProductoId().equals(productoId));

        double total = carrito.getItems().stream()
                .mapToDouble(ItemCarrito::getSubtotal)
                .sum();
        carrito.setPrecioTotal(total);

        return carrito;
    }
}
