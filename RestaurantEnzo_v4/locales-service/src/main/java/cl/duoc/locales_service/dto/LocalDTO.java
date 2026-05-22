package cl.duoc.locales_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LocalDTO {

    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío.")
    @Size(max = 150)
    private String nombre;

    @NotBlank(message = "La dirección no puede estar vacía.")
    @Size(max = 255)
    private String direccion;

    @NotBlank(message = "La comuna no puede estar vacía.")
    @Size(max = 100)
    private String comuna;

    @NotBlank(message = "El horario no puede estar vacío.")
    @Size(max = 100)
    private String horario;

    @NotNull
    private Boolean activo;
}
