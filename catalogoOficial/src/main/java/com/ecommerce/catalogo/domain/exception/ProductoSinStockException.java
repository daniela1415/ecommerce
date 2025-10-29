package com.ecommerce.catalogo.domain.exception;

public class ProductoSinStockException extends RuntimeException {
    public ProductoSinStockException(String message) {
        super(message);
    }
}
