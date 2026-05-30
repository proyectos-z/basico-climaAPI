package com.curso.integracion.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO de entrada (request) separado del DTO de salida (response).
 * Encapsula y valida los parametros de la consulta.
 */
@Schema(description = "Parametros de la consulta de clima")
public record ConsultaRequest(

		@Schema(description = "Nombre de la ciudad a consultar", example = "Lima")
		@NotBlank(message = "El parametro 'ciudad' es obligatorio")
		String ciudad
) {
}
