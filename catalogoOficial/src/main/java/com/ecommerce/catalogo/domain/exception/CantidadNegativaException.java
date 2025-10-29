package com.ecommerce.catalogo.domain.exception;

public class CantidadNegativaException extends RuntimeException {
    public CantidadNegativaException(String message) {
        super(message);
    }
}
