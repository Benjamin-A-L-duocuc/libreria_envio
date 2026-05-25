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

import libreria.envio.model.Envio;
import libreria.envio.service.EnvioService;

@RestController
@RequestMapping("api/v1/envio")

public class EnvioController {
	@Autowired
	private EnvioService envioService;

	@GetMapping
	private List<Envio> getEnvios() {
		return envioService.getEnvios();
	}

	@PostMapping
	private Envio postEnvio(@RequestBody Envio envio) {
		return envioService.postEnvio(envio);
	}

	@DeleteMapping("delete/{id}")
	private void deleteEnvio(@PathVariable Long id) {
		envioService.deleteEnvio(id);
	}

	@PutMapping("modificar/{id}")
	private Envio modificarEnvio(@PathVariable Long id, @RequestBody Envio envio) {
		return envioService.modificarEnvio(id, envio);
	}

}
