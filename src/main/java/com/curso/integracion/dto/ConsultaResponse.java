package com.curso.integracion.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Respuesta personalizada al usuario: NO reenvia el JSON crudo de la API
 * externa, sino solo lo relevante + clasificacion + recomendacion.
 */
@Schema(description = "Clima resumido + clasificacion + recomendacion")
public record ConsultaResponse(

		@Schema(description = "Ciudad consultada", example = "Lima")
		String ciudad,

		@Schema(description = "Pais (segunda API: RestCountries)", example = "Peru")
		String pais,

		@Schema(description = "Temperatura en °C", example = "22.5")
		Double temperatura,

		@Schema(description = "Descripcion del cielo", example = "nubes dispersas")
		String descripcion,

		@Schema(description = "Categoria segun temperatura", example = "TEMPLADO")
		String categoria,

		@Schema(description = "Recomendacion segun el clima",
				example = "Puedes salir con una casaca ligera.")
		String recomendacion,

		@Schema(description = "Identificador de la solucion", example = "ClimaSmart - Fred")
		String solucion
) {
}
