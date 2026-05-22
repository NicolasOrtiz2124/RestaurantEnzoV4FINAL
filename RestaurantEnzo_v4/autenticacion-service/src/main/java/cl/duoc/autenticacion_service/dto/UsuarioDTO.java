package cl.duoc.autenticacion_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UsuarioDTO {
    private Long id;

    @NotBlank(message = "El username no puede estar vacio.")
    @Size(max = 100)
    private String username;

    @NotBlank(message = "La contrasena no puede estar vacia.")
    @Size(min = 4, max = 255)
    private String password;

    @NotBlank(message = "El rol no puede estar vacio.")
    @Size(max = 50)
    private String rol;
}
