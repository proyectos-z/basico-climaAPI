package com.curso.integracion.controller;

import com.curso.integracion.dto.ConversionResponse;
import com.curso.integracion.service.ConversionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
@Tag(name = "Monedas", description = "Conversion de divisas")
public class ConversionController {

	private final ConversionService service;

	public ConversionController(ConversionService service) {
		this.service = service;
	}

	@GetMapping("/api/convertir")
	@Operation(summary = "Convierte un monto entre dos monedas")
	public ConversionResponse convertir(
			@Parameter(description = "Moneda origen ISO", example = "USD")
			@RequestParam @NotBlank String de,
			@Parameter(description = "Moneda destino ISO", example = "COP")
			@RequestParam @NotBlank String a,
			@Parameter(description = "Monto a convertir", example = "100")
			@RequestParam @Positive double monto) {
		return service.convertir(de, a, monto);
	}
}
