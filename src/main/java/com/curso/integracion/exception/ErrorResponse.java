package com.curso.integracion.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.OffsetDateTime;

/**
 * Formato uniforme de error que devuelve la API (sin stacktrace).
 */
@Schema(description = "Respuesta de error estandar")
public record ErrorResponse(

		@Schema(example = "2026-05-30T07:50:00Z")
		OffsetDateTime timestamp,

		@Schema(example = "404")
		int status,

		@Schema(example = "Not Found")
		String error,

		@Schema(example = "Ciudad no encontrada: Xyz")
		String message,

		@Schema(example = "/api/consulta")
		String path
) {
}
