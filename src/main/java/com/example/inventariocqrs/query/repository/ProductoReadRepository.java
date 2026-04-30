package com.example.inventariocqrs.query.repository;

import java.util.List;
import java.util.Optional;

import com.example.inventariocqrs.query.model.ProductoView;

public interface ProductoReadRepository {
    List<ProductoView> buscarTodos();
    Optional<ProductoView> buscarPorId(String id);
}
