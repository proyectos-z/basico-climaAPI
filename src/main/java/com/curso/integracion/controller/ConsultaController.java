package com.curso.integracion.controller;

import com.curso.integracion.dto.ConsultaRequest;
import com.curso.integracion.dto.ConsultaResponse;
import com.curso.integracion.service.ConsultaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/consulta")
@Tag(name = "Clima", description = "Consulta clima y genera recomendaciones")
public class ConsultaController {

	private final ConsultaService consultaService;

	public ConsultaController(ConsultaService consultaService) {
		this.consultaService = consultaService;
	}

	@GetMapping
	@Operation(
			summary = "Obtener recomendación climática",
			description = "Consulta el clima de una ciudad usando una API externa "
					+ "y devuelve una recomendación personalizada."
	)
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Consulta exitosa",
					content = @Content(schema = @Schema(implementation = ConsultaResponse.class))),
			@ApiResponse(responseCode = "400", description = "Parámetro 'ciudad' vacío o ausente",
					content = @Content),
			@ApiResponse(responseCode = "404", description = "Ciudad no encontrada",
					content = @Content),
			@ApiResponse(responseCode = "502", description = "API Key inválida o error en la API externa",
					content = @Content)
	})
	public ConsultaResponse consultar(@Valid ConsultaRequest request) {
		return consultaService.consultarApiExterna(request.ciudad());
	}
}
