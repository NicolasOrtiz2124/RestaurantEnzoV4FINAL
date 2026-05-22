package cl.duoc.envios_service.client;

import lombok.Data;

@Data
public class PedidoDTO {
    private Long id;
    private Long clienteId;
    private String detalle;
    private Double total;
    private String estado;
}
