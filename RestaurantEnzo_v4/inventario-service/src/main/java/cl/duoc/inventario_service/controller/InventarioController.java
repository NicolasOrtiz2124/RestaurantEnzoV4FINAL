package cl.duoc.inventario_service.controller;

import cl.duoc.inventario_service.dto.InventarioConProductoDTO;
import cl.duoc.inventario_service.dto.InventarioDTO;
import cl.duoc.inventario_service.service.InventarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/inventario")
public class InventarioController {

    @Autowired
    private InventarioService inventarioService;

    @GetMapping
    public ResponseEntity<List<InventarioDTO>> listar() {
        return ResponseEntity.ok(inventarioService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventarioDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(inventarioService.buscarPorId(id));
    }

    @GetMapping("/{id}/detalle")
    public ResponseEntity<InventarioConProductoDTO> buscarConProducto(@PathVariable Long id) {
        return ResponseEntity.ok(inventarioService.buscarConProducto(id));
    }

    @PostMapping
    public ResponseEntity<InventarioDTO> guardar(@Valid @RequestBody InventarioDTO dto) {
        return ResponseEntity.ok(inventarioService.guardar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventarioDTO> actualizar(@PathVariable Long id, @Valid @RequestBody InventarioDTO dto) {
        return ResponseEntity.ok(inventarioService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        inventarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/local/{localId}")
    public ResponseEntity<List<InventarioDTO>> porLocal(@PathVariable Long localId) {
        return ResponseEntity.ok(inventarioService.buscarPorLocal(localId));
    }
}
