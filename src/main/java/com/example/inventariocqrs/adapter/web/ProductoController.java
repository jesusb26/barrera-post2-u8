package com.example.inventariocqrs.adapter.web;

import com.example.inventariocqrs.command.*;
import com.example.inventariocqrs.command.handler.*;
import com.example.inventariocqrs.domain.ProductoId;
import com.example.inventariocqrs.query.*;
import com.example.inventariocqrs.query.handler.*;
import com.example.inventariocqrs.query.model.ProductoView;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventario")
public class ProductoController {
    private final AgregarProductoHandler agregarHandler;
    private final ActualizarStockHandler stockHandler;
    private final EliminarProductoHandler eliminarHandler;
    private final BuscarProductoQueryHandler buscarHandler;
    private final ListarProductosQueryHandler listarHandler;

    public ProductoController(AgregarProductoHandler agregarHandler,
                              ActualizarStockHandler stockHandler,
                              EliminarProductoHandler eliminarHandler,
                              BuscarProductoQueryHandler buscarHandler,
                              ListarProductosQueryHandler listarHandler) {
        this.agregarHandler = agregarHandler;
        this.stockHandler = stockHandler;
        this.eliminarHandler = eliminarHandler;
        this.buscarHandler = buscarHandler;
        this.listarHandler = listarHandler;
    }

    // --- COMANDOS ---
    @PostMapping("/productos")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> agregar(@RequestBody AgregarProductoCommand cmd) {
        ProductoId id = agregarHandler.handle(cmd);
        return Map.of("productoId", id.toString());
    }

    @PatchMapping("/productos/{id}/stock")
    public Map<String, String> actualizarStock(@PathVariable String id,
                                               @RequestBody ActualizarStockCommand cmd) {
        String msg = stockHandler.handle(new ActualizarStockCommand(id, cmd.delta(), cmd.motivo()));
        return Map.of("mensaje", msg);
    }

    @DeleteMapping("/productos/{id}")
    public void eliminar(@PathVariable String id) {
        eliminarHandler.handle(new EliminarProductoCommand(id));
    }

    // --- CONSULTAS ---
    @GetMapping("/productos")
    public List<ProductoView> listar(@RequestParam(defaultValue = "false") boolean soloDisponibles) {
        return listarHandler.handle(new ListarProductosQuery(soloDisponibles));
    }

    @GetMapping("/productos/{id}")
    public ProductoView buscar(@PathVariable String id) {
        return buscarHandler.handle(new BuscarProductoQuery(id));
    }
}
