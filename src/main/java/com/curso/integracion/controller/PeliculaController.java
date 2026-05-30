package com.curso.integracion.controller;

import com.curso.integracion.dto.PeliculaResponse;
import com.curso.integracion.service.PeliculaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
@Tag(name = "Peliculas", description = "Ficha de peliculas desde OMDb")
public class PeliculaController {

	private final PeliculaService service;

	public PeliculaController(PeliculaService service) {
		this.service = service;
	}

	@GetMapping("/api/peliculas")
	@Operation(summary = "Busca una pelicula por titulo y devuelve su ficha")
	public PeliculaResponse buscar(
			@Parameter(description = "Titulo de la pelicula", example = "Inception")
			@RequestParam @NotBlank String titulo) {
		return service.buscar(titulo);
	}
}
