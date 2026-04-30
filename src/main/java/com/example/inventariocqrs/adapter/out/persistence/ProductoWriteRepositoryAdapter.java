package com.example.inventariocqrs.adapter.out.persistence;

import com.example.inventariocqrs.domain.Producto;
import com.example.inventariocqrs.domain.ProductoId;
import com.example.inventariocqrs.command.repository.ProductoWriteRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class ProductoWriteRepositoryAdapter implements ProductoWriteRepository {
    private final ProductoJpaRepository jpa;

    public ProductoWriteRepositoryAdapter(ProductoJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public void guardar(Producto producto) {
        ProductoJpaEntity e = new ProductoJpaEntity();
        e.setId(producto.getId().toString());
        e.setNombre(producto.getNombre());
        e.setCategoria(producto.getCategoria());
        e.setPrecioUnitario(producto.getPrecioUnitario());
        e.setStockDisponible(producto.getStockDisponible());
        jpa.save(e);
    }

    @Override
    public Optional<Producto> buscarPorId(ProductoId id) {
        return jpa.findById(id.toString()).map(e ->
            new Producto(new ProductoId(UUID.fromString(e.getId())),
                         e.getNombre(),
                         e.getCategoria(),
                         e.getPrecioUnitario(),
                         e.getStockDisponible())
        );
    }

    @Override
    public void eliminarPorId(String id) {
        jpa.deleteById(id);
    }
}
