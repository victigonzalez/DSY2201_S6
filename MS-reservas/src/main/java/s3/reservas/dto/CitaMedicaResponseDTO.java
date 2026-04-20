package s3.reservas.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaMedicaResponseDTO {

	private Long id;

	private String paciente;

	private String medico;

	private LocalDate fecha;

	private LocalTime hora;

	private String estado;
}
