package cl.duoc.empleados_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmpleadoDTO {

    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío.")
    @Size(max = 150)
    private String nombre;

    @NotBlank(message = "El cargo no puede estar vacío.")
    @Size(max = 100)
    private String cargo;

    @NotNull(message = "El salario no puede ser nulo.")
    @Positive
    private Double salario;

    @NotBlank(message = "El correo no puede estar vacío.")
    @Email
    @Size(max = 150)
    private String correo;

    @NotBlank(message = "El turno no puede estar vacío.")
    @Size(max = 50)
    private String turno;

    @NotNull(message = "La fecha de ingreso no puede ser nula.")
    private LocalDate fechaIngreso;

    @NotNull
    private Long localId;
}
