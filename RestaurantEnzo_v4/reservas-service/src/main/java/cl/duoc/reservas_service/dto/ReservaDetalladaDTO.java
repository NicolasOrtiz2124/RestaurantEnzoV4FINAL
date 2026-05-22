package cl.duoc.reservas_service.dto;

import cl.duoc.reservas_service.client.ClienteDTO;
import cl.duoc.reservas_service.client.LocalDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservaDetalladaDTO {
    private Long id;
    private String fecha;
    private String hora;
    private Integer cantidadPersonas;
    private ClienteDTO cliente;
    private LocalDTO local;
}
