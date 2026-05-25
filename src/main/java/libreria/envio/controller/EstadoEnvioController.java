
package libreria.envio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import libreria.envio.model.EstadoEnvio;
import libreria.envio.service.EstadoEnvioService;

@RestController
@RequestMapping("api/v1/estado_envio")

public class EstadoEnvioController {
	@Autowired
	private EstadoEnvioService estadoEnvioService;

	@GetMapping
	private List<EstadoEnvio> getEstadosEnvio() {
		return estadoEnvioService.getEstadosEnvio();
	}

	@PostMapping
	private EstadoEnvio postEstadoEnvio(@RequestBody EstadoEnvio estadoEnvio) {
		return estadoEnvioService.postEstadoEnvio(estadoEnvio);
	}

	@DeleteMapping("delete/{id}")
	private void deleteEstadoEnvio(@PathVariable Long id) {
		estadoEnvioService.deleteEstadoEnvio(id);
	}

	@PutMapping("modificar/{id}")
	private EstadoEnvio modificarEstadoEnvio(@PathVariable Long id, @RequestBody EstadoEnvio estadoEnvio) {
		return estadoEnvioService.modificarEstadoEnvio(id, estadoEnvio);
	}

}
