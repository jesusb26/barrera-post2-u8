package com.example.inventariocqrs.domain;

public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(ProductoId id, int disponible, int solicitado) {
        super("Stock insuficiente para producto " + id +
              ". Disponible: " + disponible + ", solicitado: " + solicitado);
    }
}
