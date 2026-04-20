package s3.mascotas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrdenCompraResponseDTO {

	private Long id;

	private String producto;

	private String categoria;

	private Integer cantidad;

	private Integer precioUnitario;

	private Integer total;

	private String estado;
}
