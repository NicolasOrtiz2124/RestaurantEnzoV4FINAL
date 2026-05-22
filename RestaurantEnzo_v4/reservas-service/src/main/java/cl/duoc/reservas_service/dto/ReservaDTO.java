package cl.duoc.reservas_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservaDTO {

    private Long id;

    @NotBlank(message = "La fecha no puede estar vacía.")
    @Size(max = 20)
    private String fecha;

    @NotBlank(message = "La hora no puede estar vacía.")
    @Size(max = 10)
    private String hora;

    @NotNull(message = "La cantidad de personas no puede ser nula.")
    @Min(1) @Max(50)
    private Integer cantidadPersonas;

    @NotNull(message = "El ID del cliente no puede ser nulo.")
    private Long clienteId;

    @NotNull(message = "El ID del local no puede ser nulo.")
    private Long localId;
}
