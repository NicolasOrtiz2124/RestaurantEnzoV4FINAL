package cl.duoc.inventario_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class InventarioDTO {
    private Long id;

    @NotNull(message = "El ID del producto no puede ser nulo.")
    private Long productoId;

    @NotNull(message = "El ID del local no puede ser nulo.")
    private Long localId;

    @NotNull(message = "El stock no puede ser nulo.")
    @Min(0)
    private Integer stock;
}
