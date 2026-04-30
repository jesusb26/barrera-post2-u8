package com.example.inventariocqrs.domain;

import java.util.UUID;

public record ProductoId(UUID value) {
    public static ProductoId nuevo() {
        return new ProductoId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
