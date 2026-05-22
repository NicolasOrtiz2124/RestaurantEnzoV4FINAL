package cl.duoc.pedidos_service.dto;

import cl.duoc.pedidos_service.client.ClienteDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoConClienteDTO {
    private Long id;
    private String detalle;
    private Double total;
    private String estado;
    private ClienteDTO cliente;
}
