package cl.duoc.inventario_service.dto;

import cl.duoc.inventario_service.client.ProductoDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventarioConProductoDTO {
    private Long id;
    private Long localId;
    private Integer stock;
    private ProductoDTO producto;
}
