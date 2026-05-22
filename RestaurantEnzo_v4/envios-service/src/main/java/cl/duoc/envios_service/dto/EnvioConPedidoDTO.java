package cl.duoc.envios_service.dto;

import cl.duoc.envios_service.client.PedidoDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnvioConPedidoDTO {
    private Long id;
    private String direccion;
    private String estado;
    private String fechaEnvio;
    private PedidoDTO pedido;
}
