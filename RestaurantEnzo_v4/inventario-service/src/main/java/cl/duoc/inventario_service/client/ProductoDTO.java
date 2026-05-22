package cl.duoc.inventario_service.client;

import lombok.Data;

@Data
public class ProductoDTO {
    private Long id;
    private String nombre;
    private Double precio;
    private String categoria;
    private Boolean disponible;
}
