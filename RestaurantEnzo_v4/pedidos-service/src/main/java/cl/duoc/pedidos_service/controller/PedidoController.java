package cl.duoc.pedidos_service.controller;

import cl.duoc.pedidos_service.dto.PedidoConClienteDTO;
import cl.duoc.pedidos_service.dto.PedidoDto;
import cl.duoc.pedidos_service.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public ResponseEntity<List<PedidoDto>> listar() {
        return ResponseEntity.ok(pedidoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @GetMapping("/{id}/detalle")
    public ResponseEntity<PedidoConClienteDTO> buscarConCliente(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarConCliente(id));
    }

    @PostMapping
    public ResponseEntity<PedidoDto> guardar(@Valid @RequestBody PedidoDto dto) {
        return ResponseEntity.ok(pedidoService.guardar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoDto> actualizar(@PathVariable Long id, @Valid @RequestBody PedidoDto dto) {
        return ResponseEntity.ok(pedidoService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pedidoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<PedidoDto>> porCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(pedidoService.buscarPorCliente(clienteId));
    }
}
