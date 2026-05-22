package cl.duoc.envios_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EnvioDTO {
    private Long id;

    @NotNull(message = "El ID del pedido no puede ser nulo.")
    private Long pedidoId;

    @NotBlank(message = "La direccion no puede estar vacia.")
    @Size(max = 255)
    private String direccion;

    @NotBlank(message = "El estado no puede estar vacio.")
    @Size(max = 50)
    private String estado;

    @NotBlank(message = "La fecha de envio no puede estar vacia.")
    @Size(max = 50)
    private String fechaEnvio;
}
