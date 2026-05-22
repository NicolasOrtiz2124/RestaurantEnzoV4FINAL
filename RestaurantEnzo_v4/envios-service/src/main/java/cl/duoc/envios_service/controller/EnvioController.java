package cl.duoc.envios_service.controller;

import cl.duoc.envios_service.dto.EnvioConPedidoDTO;
import cl.duoc.envios_service.dto.EnvioDTO;
import cl.duoc.envios_service.service.EnvioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/envios")
public class EnvioController {

    @Autowired
    private EnvioService envioService;

    @GetMapping
    public ResponseEntity<List<EnvioDTO>> listar() {
        return ResponseEntity.ok(envioService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnvioDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(envioService.buscarPorId(id));
    }

    @GetMapping("/{id}/detalle")
    public ResponseEntity<EnvioConPedidoDTO> buscarConPedido(@PathVariable Long id) {
        return ResponseEntity.ok(envioService.buscarConPedido(id));
    }

    @PostMapping
    public ResponseEntity<EnvioDTO> guardar(@Valid @RequestBody EnvioDTO dto) {
        return ResponseEntity.ok(envioService.guardar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EnvioDTO> actualizar(@PathVariable Long id, @Valid @RequestBody EnvioDTO dto) {
        return ResponseEntity.ok(envioService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        envioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
