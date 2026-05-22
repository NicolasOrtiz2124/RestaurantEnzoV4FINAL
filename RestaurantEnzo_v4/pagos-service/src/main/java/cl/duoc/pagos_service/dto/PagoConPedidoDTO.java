package cl.duoc.pagos_service.dto;

import cl.duoc.pagos_service.client.PedidoDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PagoConPedidoDTO {
    private Long id;
    private Double monto;
    private String metodoPago;
    private String estado;
    private PedidoDTO pedido;
}
