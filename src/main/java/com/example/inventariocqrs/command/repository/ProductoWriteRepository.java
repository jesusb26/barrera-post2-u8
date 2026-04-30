package com.example.inventariocqrs.command.repository;

import java.util.Optional;

import com.example.inventariocqrs.domain.Producto;
import com.example.inventariocqrs.domain.ProductoId;

public interface ProductoWriteRepository {
    void guardar(Producto producto);
    Optional<Producto> buscarPorId(ProductoId id);
    void eliminarPorId(String id);
}
