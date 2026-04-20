package s3.mascotas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import s3.mascotas.dto.OrdenCompraRequestDTO;
import s3.mascotas.dto.OrdenCompraResponseDTO;
import s3.mascotas.service.OrdenService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/ordenes")
public class OrdenController {

	private final OrdenService ordenService;

	public OrdenController(OrdenService ordenService) {

		this.ordenService = ordenService;
	}

	@GetMapping
	public ResponseEntity<List<OrdenCompraResponseDTO>> obtenerTodas() {

		return ResponseEntity.ok(ordenService.obtenerTodas());
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {

		OrdenCompraResponseDTO orden = ordenService.obtenerPorId(id);

		if (orden == null) {

			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(orden);
	}

	@GetMapping("/buscar-parcial")
	public ResponseEntity<List<OrdenCompraResponseDTO>> buscarPorProductoParcial(@RequestParam String producto) {

		return ResponseEntity.ok(ordenService.buscarPorProductoParcial(producto));
	}

	@GetMapping("/jpql/activas")
	public ResponseEntity<List<OrdenCompraResponseDTO>> obtenerActivasJPQL() {

		return ResponseEntity.ok(ordenService.obtenerOrdenesActivasJPQL());
	}

	@GetMapping("/jpql/estado")
	public ResponseEntity<List<OrdenCompraResponseDTO>> buscarPorEstadoJPQL(@RequestParam String estado) {

		return ResponseEntity.ok(ordenService.buscarPorEstadoJPQL(estado));
	}

	@GetMapping("/jpql/categoria")
	public ResponseEntity<List<OrdenCompraResponseDTO>> buscarPorCategoriaJPQL(@RequestParam String categoria) {

		return ResponseEntity.ok(ordenService.buscarPorCategoriaJPQL(categoria));
	}

	@GetMapping("/nativo/activas")
	public ResponseEntity<List<OrdenCompraResponseDTO>> obtenerActivasNativo() {

		return ResponseEntity.ok(ordenService.obtenerOrdenesActivasNativo());
	}

	@GetMapping("/nativo/estado")
	public ResponseEntity<List<OrdenCompraResponseDTO>> buscarPorEstadoNativo(@RequestParam String estado) {

		return ResponseEntity.ok(ordenService.buscarPorEstadoNativo(estado));
	}

	@GetMapping("/nativo/categoria")
	public ResponseEntity<List<OrdenCompraResponseDTO>> buscarPorCategoriaNativo(@RequestParam String categoria) {

		return ResponseEntity.ok(ordenService.buscarPorCategoriaNativo(categoria));
	}

	@PostMapping
	public ResponseEntity<OrdenCompraResponseDTO> crearOrden(@Valid @RequestBody OrdenCompraRequestDTO ordenRequest) {

		OrdenCompraResponseDTO ordenCreada = ordenService.crearOrden(ordenRequest);
		return ResponseEntity.status(HttpStatus.CREATED).body(ordenCreada);
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> actualizarOrden(@PathVariable Long id,
			@Valid @RequestBody OrdenCompraRequestDTO ordenRequest) {

		OrdenCompraResponseDTO ordenActualizada = ordenService.actualizarOrden(id, ordenRequest);

		if (ordenActualizada == null) {

			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(ordenActualizada);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> eliminarOrden(@PathVariable Long id) {

		boolean eliminado = ordenService.eliminarOrden(id);

		if (!eliminado) {

			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.noContent().build();
	}

	@PutMapping("/{id}/desactivar")
	public ResponseEntity<?> desactivarOrden(@PathVariable Long id) {

		boolean desactivado = ordenService.eliminarOrdenLogica(id);

		if (!desactivado) {

			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.noContent().build();
	}
}
