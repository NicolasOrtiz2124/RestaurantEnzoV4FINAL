package cl.duoc.productos_service.Controller;

import cl.duoc.productos_service.Dto.ProductoDto;
import cl.duoc.productos_service.Service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public ResponseEntity<List<ProductoDto>> obtenerTodos() {
        return ResponseEntity.ok(productoService.obtenerTodos());
    }

    @PostMapping
    public ResponseEntity<ProductoDto> guardar(@Valid @RequestBody ProductoDto dto) {
        return ResponseEntity.ok(productoService.guardar(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDto> actualizar(@PathVariable Long id, @Valid @RequestBody ProductoDto dto) {
        return ResponseEntity.ok(productoService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ProductoDto>> porCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(productoService.buscarPorCategoria(categoria));
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<ProductoDto>> disponibles() {
        return ResponseEntity.ok(productoService.buscarDisponibles());
    }

    @GetMapping("/precio")
    public ResponseEntity<List<ProductoDto>> porRangoPrecio(@RequestParam Double min, @RequestParam Double max) {
        return ResponseEntity.ok(productoService.buscarPorRangoPrecio(min, max));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ProductoDto>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(productoService.buscarPorNombre(nombre));
    }
}
