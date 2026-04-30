package com.example.inventariocqrs.adapter.out.persistence;

import com.example.inventariocqrs.query.model.ProductoView;
import com.example.inventariocqrs.query.repository.ProductoReadRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductoReadRepositoryAdapter implements ProductoReadRepository {
    private final ProductoJpaRepository jpa;

    public ProductoReadRepositoryAdapter(ProductoJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<ProductoView> buscarTodos() {
        return jpa.findAll().stream()
                .map(e -> new ProductoView(
                        e.getId(),
                        e.getNombre(),
                        e.getCategoria(),
                        e.getPrecioUnitario(),
                        e.getStockDisponible(),
                        ProductoView.calcularEstado(e.getStockDisponible())
                ))
                .toList();
    }

    @Override
    public Optional<ProductoView> buscarPorId(String id) {
        return jpa.findById(id).map(e ->
                new ProductoView(
                        e.getId(),
                        e.getNombre(),
                        e.getCategoria(),
                        e.getPrecioUnitario(),
                        e.getStockDisponible(),
                        ProductoView.calcularEstado(e.getStockDisponible())
                ));
    }
}
