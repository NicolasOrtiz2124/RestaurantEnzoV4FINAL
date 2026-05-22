package cl.duoc.pagos_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PagoDTO {
    private Long id;

    @NotNull(message = "El monto no puede ser nulo.")
    @Positive
    private Double monto;

    @NotBlank(message = "El metodo de pago no puede estar vacio.")
    @Size(max = 50)
    private String metodoPago;

    @NotBlank(message = "El estado no puede estar vacio.")
    @Size(max = 50)
    private String estado;

    @NotNull(message = "El ID del pedido no puede ser nulo.")
    private Long pedidoId;
}
