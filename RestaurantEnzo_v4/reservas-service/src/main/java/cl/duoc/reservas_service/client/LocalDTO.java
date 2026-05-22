package cl.duoc.reservas_service.client;

import lombok.Data;

@Data
public class LocalDTO {
    private Long id;
    private String nombre;
    private String direccion;
    private String comuna;
    private String horario;
    private Boolean activo;
}
